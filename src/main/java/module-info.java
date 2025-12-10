module com.example.formation {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.formation to javafx.fxml;
    exports com.example.formation;
    exports com.example.formation.controller;
    opens com.example.formation.controller to javafx.fxml;
}