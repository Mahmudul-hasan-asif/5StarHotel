package com.example._starhotel.Controller;

import com.example._starhotel.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.stage.Stage;


import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.io.IOException;

public class GmDashboard_controller {

    @javafx.fxml.FXML
    public Label WelcomeLabel;
    @javafx.fxml.FXML
    public Button LogoutBtn;

    @javafx.fxml.FXML
    public void FinanceFxmlLoad(javafx.event.ActionEvent actionEvent) throws IOException {
        switchScene("gm_goal1.fxml",actionEvent);

    }

    @javafx.fxml.FXML
    public void kpiDashboardFxmlLoad(ActionEvent actionEvent) {
        switchScene("gm_goal2.fxml",actionEvent);
    }

    @javafx.fxml.FXML
    public void vendorsFxmlLoad(ActionEvent actionEvent) {
        switchScene("gm_goal3.fxml",actionEvent);
    }

    @javafx.fxml.FXML
    public void guestFeedbackFxmlLoad(ActionEvent actionEvent) {
        switchScene("gm_goal4.fxml",actionEvent);
    }

    @javafx.fxml.FXML
    public void RoomPriceFxmlLoad(ActionEvent actionEvent) {
        switchScene("gm_goal5.fxml",actionEvent);
    }

    @javafx.fxml.FXML
    public void PromotionsFxmlLoad(ActionEvent actionEvent) {
        switchScene("gm_goal6.fxml",actionEvent);
    }

    @javafx.fxml.FXML
    public void overtimeFxmlLoad(ActionEvent actionEvent) {
        switchScene("gm_goal7.fxml",actionEvent);
    }

    @javafx.fxml.FXML
    public void MeetingFxmlLoad(ActionEvent actionEvent) {
        switchScene("gm_goal8.fxml",actionEvent);
    }

    @javafx.fxml.FXML
    public void LogoutOnAction(ActionEvent actionEvent) {
    }


    private void switchScene(String fxmlFile, ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) LogoutBtn.getScene().getWindow();
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            // Optional: show an Alert here instead of only printing
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



}
