module com.example._starhotel {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;



    opens com.example._starhotel to javafx.fxml;
    exports com.example._starhotel;
    exports com.example._starhotel.Controller;
    opens com.example._starhotel.Controller to javafx.fxml;
}