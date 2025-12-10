package com.example.formation.controller;

import com.example.formation.dao.FormationImp;
import com.example.formation.dao.StudentImp;
import com.example.formation.model.Formation;
import com.example.formation.model.Student;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class FormationController {
    @FXML
    private Button btnRemoveStudent;

    @FXML private ComboBox<Formation> comboFormation;
    @FXML private TableView<Student> tableStudents;

    @FXML private TableColumn<Student, String> colId;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, Float> colMoyenne;

    @FXML private TextField txtId;
    @FXML private TextField txtName;

    private final FormationImp formationDAO = new FormationImp();
    private final StudentImp studentDAO = new StudentImp();

    @FXML
    public void initialize() {

        // Colonnes students
        colId.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getId()));
        colName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        colMoyenne.setCellValueFactory(c -> new SimpleFloatProperty(c.getValue().getMoyenne()).asObject());
        btnRemoveStudent.setVisible(false);
        btnRemoveStudent.setManaged(false);
        // Charger les formations
        loadFormations();

        // Quand l'utilisateur change la sélection → remplir les champs + charger étudiants
        comboFormation.setOnAction(e -> {
            fillForm();
            loadStudents();
        });
    }

    /** Charger toutes les formations **/
    private void loadFormations() {
        try {
            List<Formation> list = formationDAO.getAll().orElse(List.of());
            comboFormation.getItems().setAll(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Charger les étudiants d'une formation **/
    private void loadStudents() {
        try {
            Formation f = comboFormation.getValue();
            if (f == null) return;

            List<Student> list = studentDAO.getByFormation(f.getId());
            tableStudents.getItems().setAll(list);

            // 👉 MASQUER le bouton si 0 étudiants
            btnRemoveStudent.setVisible(!list.isEmpty());
            btnRemoveStudent.setManaged(!list.isEmpty());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // --------------------- CRUD FORMATION ----------------------

    @FXML
    private void addFormation() {
        try {
            Formation f = new Formation(txtId.getText(), txtName.getText());
            formationDAO.create(f);
            loadFormations();
            alert("Formation ajoutée !");
            clearForm();
        } catch (Exception e) {
            alert(e.getMessage());
        }
    }

    @FXML
    private void editFormation() {

        Formation selected = comboFormation.getValue();
        if (selected == null) {
            alert("Sélectionnez une formation d'abord.");
            return;
        }

        try {
            Formation updated = new Formation(
                    txtId.getText(),
                    txtName.getText()
            );

            formationDAO.update(updated);
            loadFormations();
            alert("Formation modifiée !");
            clearForm();

        } catch (Exception e) {
            alert(e.getMessage());
        }
    }

    @FXML
    private void deleteFormation() {
        try {
            Formation f = comboFormation.getValue();
            if (f == null) {
                alert("Sélectionnez une formation.");
                return;
            }
            formationDAO.delete(f.getId());
            loadFormations();
            tableStudents.getItems().clear();
            alert("Formation supprimée !");
            clearForm();
        } catch (Exception e) {
            alert(e.getMessage());
        }
    }

    /** Retirer un étudiant → l’affecter à une autre formation **/
    @FXML
    private void removeStudent() {

        Student s = tableStudents.getSelectionModel().getSelectedItem();
        if (s == null) {
            alert("Sélectionnez un étudiant.");
            return;
        }

        // Popup choix formation
        ChoiceDialog<Formation> dialog =
                new ChoiceDialog<>(null, comboFormation.getItems());
        dialog.setTitle("Réassignation");
        dialog.setHeaderText("Sélectionnez une nouvelle formation pour l'étudiant");
        dialog.setContentText("Nouvelle formation :");

        var result = dialog.showAndWait();

        if (result.isPresent()) {
            Formation newF = result.get();
            try {
                Student updated = new Student(
                        s.getId(),
                        s.getName(),
                        s.getMoyenne(),
                        newF.getId()
                );

                studentDAO.update(updated);
                loadStudents();
                alert("Étudiant réaffecté à " + newF.getName());

            } catch (Exception e) {
                alert(e.getMessage());
            }
        }
    }

    /** Pré-remplit les champs avec la formation sélectionnée **/
    @FXML
    private void fillForm() {

        Formation f = comboFormation.getValue();
        if (f == null) {
            clearForm();
            return;
        }

        txtId.setText(f.getId());
        txtName.setText(f.getName());
    }

    private void clearForm() {
        txtId.clear();
        txtName.clear();
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }
}
