package code;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Universal JSON reader - the file counterpart of {@link Skan}.
 * No external libraries: contains a small JSON parser and maps JSON objects
 * onto classes with public fields (by field name).
 *
 * Data folder: system property "data.dir" (default "data").
 */
public class ReadJson {

    public static Path dataPath(String file) {
        return Path.of(System.getProperty("data.dir", "data"), file);
    }

    /** Parses a JSON file into Map / List / String / Long / Double / Boolean / null. */
    public static Object readJson(String path) {
        try {
            String text = Files.readString(Path.of(path), StandardCharsets.UTF_8);
            return new Parser(text, path).parseDocument();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read JSON file " + path, e);
        }
    }

    /** Reads a JSON array of objects into a list of {@code type}. */
    public static <T> List<T> readList(String path, Class<T> type) {
        Object root = readJson(path);
        if (!(root instanceof List<?> list)) {
            throw new IllegalArgumentException(path + ": expected a JSON array");
        }
        List<T> out = new ArrayList<>();
        for (Object o : list) {
            out.add(type.cast(convert(o, type)));
        }
        return out;
    }

    /** Reads one JSON object into {@code type}. */
    public static <T> T readObject(String path, Class<T> type) {
        return type.cast(convert(readJson(path), type));
    }

    /** Value of a public field, by name (used by JsonTable lookups). */
    public static Object fieldValue(Object obj, String name) {
        try {
            return obj.getClass().getField(name).get(obj);
        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException(obj.getClass().getSimpleName() + " has no field " + name, e);
        }
    }

    // ------------------------------------------------------------------ mapping

    static Object convert(Object raw, Type type) {
        if (type instanceof ParameterizedType pt) {
            Class<?> rawCls = (Class<?>) pt.getRawType();
            Type[] args = pt.getActualTypeArguments();
            if (raw == null) {
                return List.class.isAssignableFrom(rawCls) ? new ArrayList<>() : new LinkedHashMap<>();
            }
            if (List.class.isAssignableFrom(rawCls)) {
                List<Object> out = new ArrayList<>();
                for (Object o : asList(raw)) {
                    out.add(convert(o, args[0]));
                }
                return out;
            }
            if (Map.class.isAssignableFrom(rawCls)) {
                Map<String, Object> out = new LinkedHashMap<>();
                for (Map.Entry<String, Object> e : asMap(raw).entrySet()) {
                    out.put(e.getKey(), convert(e.getValue(), args[1]));
                }
                return out;
            }
            return convert(raw, rawCls);
        }
        Class<?> cls = (Class<?>) type;
        if (raw == null) {
            if (cls == int.class || cls == long.class) return 0;
            if (cls == double.class) return 0.0;
            if (cls == boolean.class) return false;
            return null;
        }
        if (cls == Object.class) return raw;
        if (cls == String.class) return raw instanceof Double d && d == Math.rint(d) ? String.valueOf(d.longValue()) : String.valueOf(raw);
        if (cls == int.class || cls == Integer.class) return number(raw).intValue();
        if (cls == long.class || cls == Long.class) return number(raw).longValue();
        if (cls == double.class || cls == Double.class) return number(raw).doubleValue();
        if (cls == boolean.class || cls == Boolean.class) {
            return raw instanceof Boolean b ? b : number(raw).doubleValue() != 0;
        }
        if (List.class.isAssignableFrom(cls)) return new ArrayList<>(asList(raw));
        if (Map.class.isAssignableFrom(cls)) return new LinkedHashMap<>(asMap(raw));

        Map<String, Object> m = asMap(raw);
        try {
            Object obj = cls.getDeclaredConstructor().newInstance();
            for (Field f : cls.getFields()) {
                if (Modifier.isStatic(f.getModifiers()) || !m.containsKey(f.getName())) continue;
                f.set(obj, convert(m.get(f.getName()), f.getGenericType()));
            }
            return obj;
        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException("Cannot build " + cls.getSimpleName() + " from JSON", e);
        }
    }

    private static Number number(Object raw) {
        if (raw instanceof Number n) return n;
        if (raw instanceof Boolean b) return b ? 1 : 0;
        try {
            return Double.parseDouble(String.valueOf(raw).trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Expected a number but got \"" + raw + "\"");
        }
    }

    @SuppressWarnings("unchecked")
    private static List<Object> asList(Object raw) {
        if (raw instanceof List<?> l) return (List<Object>) l;
        throw new IllegalArgumentException("Expected a JSON array but got " + raw);
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> asMap(Object raw) {
        if (raw instanceof Map<?, ?> m) return (Map<String, Object>) m;
        throw new IllegalArgumentException("Expected a JSON object but got " + raw);
    }

    // ------------------------------------------------------------------ parser

    private static final class Parser {
        private final String s;
        private final String source;
        private int i;

        Parser(String s, String source) {
            this.s = s;
            this.source = source;
        }

        Object parseDocument() {
            skipWs();
            Object v = value();
            skipWs();
            if (i != s.length()) throw error("unexpected text after the JSON value");
            return v;
        }

        private Object value() {
            skipWs();
            if (i >= s.length()) throw error("unexpected end of file");
            char c = s.charAt(i);
            return switch (c) {
                case '{' -> object();
                case '[' -> array();
                case '"' -> string();
                case 't' -> literal("true", Boolean.TRUE);
                case 'f' -> literal("false", Boolean.FALSE);
                case 'n' -> literal("null", null);
                default -> number();
            };
        }

        private Map<String, Object> object() {
            Map<String, Object> m = new LinkedHashMap<>();
            i++;
            skipWs();
            if (peek() == '}') { i++; return m; }
            while (true) {
                skipWs();
                if (peek() != '"') throw error("expected a property name");
                String key = string();
                skipWs();
                expect(':');
                m.put(key, value());
                skipWs();
                char c = next();
                if (c == '}') return m;
                if (c != ',') throw error("expected ',' or '}'");
            }
        }

        private List<Object> array() {
            List<Object> l = new ArrayList<>();
            i++;
            skipWs();
            if (peek() == ']') { i++; return l; }
            while (true) {
                l.add(value());
                skipWs();
                char c = next();
                if (c == ']') return l;
                if (c != ',') throw error("expected ',' or ']'");
            }
        }

        private String string() {
            expect('"');
            StringBuilder b = new StringBuilder();
            while (true) {
                char c = next();
                if (c == '"') return b.toString();
                if (c != '\\') { b.append(c); continue; }
                char e = next();
                switch (e) {
                    case '"', '\\', '/' -> b.append(e);
                    case 'b' -> b.append('\b');
                    case 'f' -> b.append('\f');
                    case 'n' -> b.append('\n');
                    case 'r' -> b.append('\r');
                    case 't' -> b.append('\t');
                    case 'u' -> {
                        if (i + 4 > s.length()) throw error("bad \\u escape");
                        b.append((char) Integer.parseInt(s.substring(i, i + 4), 16));
                        i += 4;
                    }
                    default -> throw error("bad escape \\" + e);
                }
            }
        }

        private Object number() {
            int start = i;
            while (i < s.length() && "+-0123456789.eE".indexOf(s.charAt(i)) >= 0) i++;
            String t = s.substring(start, i);
            if (t.isEmpty()) throw error("unexpected character '" + s.charAt(start) + "'");
            try {
                if (t.contains(".") || t.contains("e") || t.contains("E")) return Double.parseDouble(t);
                return Long.parseLong(t);
            } catch (NumberFormatException e) {
                throw error("bad number " + t);
            }
        }

        private Object literal(String word, Object v) {
            if (!s.startsWith(word, i)) throw error("unexpected token");
            i += word.length();
            return v;
        }

        private void skipWs() {
            while (i < s.length() && java.lang.Character.isWhitespace(s.charAt(i))) i++;
        }

        private char peek() {
            return i < s.length() ? s.charAt(i) : '\0';
        }

        private char next() {
            if (i >= s.length()) throw error("unexpected end of file");
            return s.charAt(i++);
        }

        private void expect(char c) {
            if (next() != c) throw error("expected '" + c + "'");
        }

        private IllegalArgumentException error(String msg) {
            int line = 1;
            for (int k = 0; k < Math.min(i, s.length()); k++) if (s.charAt(k) == '\n') line++;
            return new IllegalArgumentException(source + " (line " + line + "): " + msg);
        }
    }
}
