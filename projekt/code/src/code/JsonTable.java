package code;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic lookup table loaded from one JSON file through {@link ReadJson}.
 * Replaces the long IF-chains of the spreadsheet with three lookups.
 *
 * @param <T> row type (a class with public fields named like the JSON keys)
 */
public class JsonTable<T> extends ReadJson {

    protected final List<T> rows;
    private final String keyField;
    private final String thresholdField;

    public JsonTable(String file, Class<T> type, String keyField, String thresholdField) {
        this.rows = readList(dataPath(file).toString(), type);
        this.keyField = keyField;
        this.thresholdField = thresholdField;
    }

    /** Exact lookup by the key field (case-insensitive); null when missing. */
    public T row(Object key) {
        String k = String.valueOf(key).trim();
        for (T r : rows) {
            if (String.valueOf(fieldValue(r, keyField)).trim().equalsIgnoreCase(k)) return r;
        }
        return null;
    }

    /** All values of one column. */
    public List<Object> column(String name) {
        List<Object> out = new ArrayList<>();
        for (T r : rows) out.add(fieldValue(r, name));
        return out;
    }

    /** Row with the highest threshold that is still {@code <= value}; null when none. */
    public T byThreshold(double value) {
        T best = null;
        double bestT = Double.NEGATIVE_INFINITY;
        for (T r : rows) {
            double t = ((Number) fieldValue(r, thresholdField)).doubleValue();
            if (t <= value && t > bestT) {
                best = r;
                bestT = t;
            }
        }
        return best;
    }

    public List<T> all() {
        return rows;
    }
}
