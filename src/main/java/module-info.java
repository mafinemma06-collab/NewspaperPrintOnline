module org.example.simulatingnewspaper {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.simulatingnewspaper to javafx.fxml;
    exports org.example.simulatingnewspaper;
}