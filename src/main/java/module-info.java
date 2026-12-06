module com.example.cmsc23mpranarubinas {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cmsc23mpranarubinas to javafx.fxml;
    exports com.example.cmsc23mpranarubinas;
}