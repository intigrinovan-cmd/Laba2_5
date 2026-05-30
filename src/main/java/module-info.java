module com.example.laba2_5 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.laba2_5 to javafx.fxml;
    exports com.example.laba2_5;
}