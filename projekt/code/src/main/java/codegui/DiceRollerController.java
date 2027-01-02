package codegui;

import code.Dice;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;

public class DiceRollerController {

    @FXML private TextField customSidesField;
    @FXML private ListView<String> dicePoolListView;
    @FXML private TextArea resultsArea;
    @FXML private Label sumLabel;
    @FXML private Label errorLabel;

    private final List<Integer> customPool = new ArrayList<>();

    @FXML
    private void handleQuickAdd(ActionEvent event) {
        clearError();
        Button btn = (Button) event.getSource();
        int sides = Integer.parseInt(btn.getUserData().toString());
        addDieToPool(sides);
    }

    @FXML
    private void handleAddDie() {
        clearError();
        try {
            int sides = Integer.parseInt(customSidesField.getText().trim());
            if (sides < 1) {
                showError("A die needs at least 1 side.");
                return;
            }
            addDieToPool(sides);
            customSidesField.clear();
            customSidesField.requestFocus();
        } catch (NumberFormatException e) {
            showError("Enter a valid number of sides (e.g. 20, 100).");
        }
    }

    private void addDieToPool(int sides) {
        customPool.add(sides);
        dicePoolListView.getItems().add("d" + sides);
    }

    @FXML
    private void handleClearPool() {
        clearError();
        customPool.clear();
        dicePoolListView.getItems().clear();
        resultsArea.clear();
        sumLabel.setText("0");
    }

    @FXML
    private void handleRollPool() {
        clearError();
        if (customPool.isEmpty()) {
            showError("Add at least one die first.");
            return;
        }

        List<String> summaryEntries = new ArrayList<>();
        int sum = 0;

        for (int sides : customPool) {
            int rolled = Dice.rollNumber(sides);
            summaryEntries.add("d" + sides + ": " + rolled);
            sum += rolled;
        }

        resultsArea.setText(String.join("   |   ", summaryEntries));
        sumLabel.setText(String.valueOf(sum));
    }

    private void showError(String message) {
        errorLabel.setText(message);
    }

    private void clearError() {
        errorLabel.setText("");
    }
}