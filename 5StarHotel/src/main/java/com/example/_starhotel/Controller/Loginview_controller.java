package com.example._starhotel.Controller;

import com.example._starhotel.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Scene;


import java.io.IOException;

public class Loginview_controller {
    @javafx.fxml.FXML
    private PasswordField Password_tf;
    @javafx.fxml.FXML
    private TextField Username_tf;

    @javafx.fxml.FXML
    public void LoginOnAction(ActionEvent actionEvent) throws IOException {


        String email = Username_tf.getText().toUpperCase();
        String password = Password_tf.getText().toUpperCase();
        if(email.equals("GMANAGER") && password.equals("ADMIN")){
            // Load the new scene
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("GMDashBoard-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) Username_tf.getScene().getWindow();
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            System.out.println("Login clicked");
        }else{

        }

    }
}
