module com.example.test2sda_2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.test2sda_2 to javafx.fxml;
    exports com.example.test2sda_2;
}