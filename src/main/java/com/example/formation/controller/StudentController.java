package com.example.formation.controller;

import com.example.formation.dao.StudentImp;
import com.example.formation.model.Student;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class StudentController {

    @FXML private TableView<Student> tableStudents;
    @FXML private TableColumn<Student, String> colId;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, Float> colMoyenne;
    @FXML private TableColumn<Student, String> colFormation;

    @FXML private TextField txtId;
    @FXML private TextField txtName;
    @FXML private TextField txtMoyenne;
    @FXML private TextField txtFormationId;

    private final StudentImp studentDAO = new StudentImp();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getId()));
        colName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getName()));
        colFormation.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFormationId()));

        colMoyenne.setCellValueFactory(c ->
                new javafx.beans.property.SimpleFloatProperty(c.getValue().getMoyenne()).asObject()
        );

        loadStudents();
    }

    private void loadStudents() {
        try {
            tableStudents.getItems().setAll(studentDAO.getAll().orElse(List.of()));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void addStudent() {
        try {
            Student s = new Student(
                    txtId.getText(),
                    txtName.getText(),
                    Float.parseFloat(txtMoyenne.getText()),
                    txtFormationId.getText()
            );

            studentDAO.create(s);
            loadStudents();
            clear();
            alert("Étudiant ajouté !");
        } catch (Exception e){ alert(e.getMessage()); }
    }

    @FXML
    private void editStudent() {

        Student selected = tableStudents.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Sélectionnez un étudiant."); return; }

        try {
            Student updated = new Student(
                    txtId.getText(),
                    txtName.getText(),
                    Float.parseFloat(txtMoyenne.getText()),
                    txtFormationId.getText()
            );

            studentDAO.update(updated);
            loadStudents();
            clear();
            alert("Étudiant modifié !");
        } catch (Exception e){ alert(e.getMessage()); }
    }

    @FXML
    private void deleteStudent() {
        Student selected = tableStudents.getSelectionModel().getSelectedItem();
        if (selected == null) { alert("Sélectionnez un étudiant."); return; }

        try {
            studentDAO.delete(selected.getId());
            loadStudents();
            clear();
            alert("Étudiant supprimé !");
        } catch (Exception e){ alert(e.getMessage()); }
    }

    @FXML
    private void fillForm() {
        Student s = tableStudents.getSelectionModel().getSelectedItem();
        if (s == null) return;

        txtId.setText(s.getId());
        txtName.setText(s.getName());
        txtMoyenne.setText(String.valueOf(s.getMoyenne()));
        txtFormationId.setText(s.getFormationId());
    }

    private void clear() {
        txtId.clear();
        txtName.clear();
        txtMoyenne.clear();
        txtFormationId.clear();
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }
}
