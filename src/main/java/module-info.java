module oop.practice.project {
    requires javafx.controls;
    requires javafx.fxml;


    opens oop.practice.project to javafx.fxml;
    exports oop.practice.project;
}