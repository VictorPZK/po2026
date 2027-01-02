package codegui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class CharacterSheetController {

    @FXML private GridPane skillsGrid;

    private static final List<String> SKILLS = List.of(
            "dodge (ag)", "accuracy (ag)", "stealth (ag)", "lockpick (ag)", "acrobatics (ag)",
            "riding (ag)", "Artistics (ag)", "pickpocket (ag)", "endurance (str+ag)", "tackling (str)",
            "throw (str)", "atletics (str)", "pin (str)", "parry (str)", "Threatening (str)",
            "Magical effectiveness (wis)", "perception (wis)", "intuition (wis)", "willpower (wis)",
            "education (wis)", "arcane (wis)", "survival (wis)", "medicine (wis)",
            "leadership (cha+wis)", "religion (cha+wis)", "tame (cha)", "persuasion (cha)",
            "performance (cha)", "deception (cha)", "intimidation (cha)", "seduction (cha)"
    );

    @FXML
    private void initialize() {
        String inputStyle = "-fx-background-color: #d7c7a9; -fx-text-fill: #231c16; -fx-border-color: #231c16; -fx-border-width: 1; -fx-background-radius: 0; -fx-border-radius: 0;";
        String calcStyle  = "-fx-background-color: #b8a484; -fx-text-fill: #231c16; -fx-border-color: #231c16; -fx-border-width: 1; -fx-background-radius: 0; -fx-border-radius: 0;";

        for (int i = 0; i < SKILLS.size(); i++) {
            int row = i + 1;
            Label name = new Label(SKILLS.get(i));
            name.setStyle("-fx-text-fill: #231c16; -fx-font-size: 11px;");

            TextField points = new TextField(); points.setStyle(inputStyle);
            TextField reroll = new TextField(); reroll.setStyle(calcStyle); reroll.setEditable(false);
            TextField mod    = new TextField(); mod.setStyle(inputStyle);
            TextField thrw   = new TextField(); thrw.setStyle(calcStyle); thrw.setEditable(false);

            skillsGrid.addRow(row, name, points, reroll, mod, thrw);
        }
    }

    @FXML
    private void handleOpenDicePopup() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/dice-roller-view.fxml"));
        Stage popup = new Stage();
        popup.setTitle("Dice Roller");
        popup.setScene(new Scene(root));
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.showAndWait();
    }
}