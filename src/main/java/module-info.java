module com.jupiter.gcash{
    requires javafx.controls;
    requires javafx.fxml;
    requires okhttp3;
    requires com.fasterxml.jackson.databind;


    opens com.jupiter.gcash to javafx.fxml;
    opens com.jupiter.gcash.controller to javafx.fxml;
    exports com.jupiter.gcash.controller to javafx.fxml;
    exports com.jupiter.gcash.model to com.fasterxml.jackson.databind;
    exports com.jupiter.gcash;
}
