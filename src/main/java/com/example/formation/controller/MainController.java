package com.example.formation.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

public class MainController {

    @FXML private AnchorPane contentArea;

    @FXML private Button btnDashboard;
    @FXML private Button btnFormations;
    @FXML private Button btnStudents;

    private String defaultStyleDashboard;
    private String defaultStyleFormations;
    private String defaultStyleStudents;

    @FXML
    public void initialize() {

        // Sauvegarder les styles EXACTEMENT comme dans ton FXML
        defaultStyleDashboard = btnDashboard.getStyle();
        defaultStyleFormations = btnFormations.getStyle();
        defaultStyleStudents = btnStudents.getStyle();

        // Charger Dashboard par défaut
        openDashboard();
        setActive(btnDashboard);
    }

    private void loadPage(String fxml) {
        try {
            AnchorPane pane = FXMLLoader.load(
                    getClass().getResource("/com/example/formation/view/" + fxml));

            contentArea.getChildren().setAll(pane);
            AnchorPane.setTopAnchor(pane, 0.0);
            AnchorPane.setBottomAnchor(pane, 0.0);
            AnchorPane.setLeftAnchor(pane, 0.0);
            AnchorPane.setRightAnchor(pane, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /** Applique le style sélectionné */
    private void setActive(Button active) {

        // Remettre styles d’origine
        btnDashboard.setStyle(defaultStyleDashboard);
        btnFormations.setStyle(defaultStyleFormations);
        btnStudents.setStyle(defaultStyleStudents);

        // Style ACTIF : juste ton ancienne couleur highlight
        active.setStyle(
                "-fx-background-color: rgba(255,255,255,0.15);" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-padding: 15 20;" +
                        "-fx-font-size: 15px;" +
                        "-fx-font-weight: 500;"
        );
    }

    @FXML
    private void openDashboard() {
        loadPage("dashboard.fxml");
        setActive(btnDashboard);
    }

    @FXML
    private void openFormations() {
        loadPage("formations.fxml");
        setActive(btnFormations);
    }

    @FXML
    private void openStudents() {
        loadPage("students.fxml");
        setActive(btnStudents);
    }

}
