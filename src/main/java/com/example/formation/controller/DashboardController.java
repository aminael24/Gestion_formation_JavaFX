package com.example.formation.controller;

import com.example.formation.dao.FormationImp;
import com.example.formation.dao.StudentImp;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {

    @FXML private Label lblTotalFormations;
    @FXML private Label lblTotalStudents;

    private final FormationImp formationDAO = new FormationImp();
    private final StudentImp studentDAO = new StudentImp();

    @FXML
    public void initialize() {
        try {
            int nbF = formationDAO.countAll();
            int nbS = studentDAO.countAll();
            lblTotalFormations.setText(String.valueOf(nbF));
            lblTotalStudents.setText(String.valueOf(nbS));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
