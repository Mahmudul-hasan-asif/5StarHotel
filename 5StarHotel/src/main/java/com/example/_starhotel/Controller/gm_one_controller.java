package com.example._starhotel.Controller;

import com.example._starhotel.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class gm_one_controller {
    @javafx.fxml.FXML
    private TableView tblPendingInvoices;
    @javafx.fxml.FXML
    private Button btnBack;
    @javafx.fxml.FXML
    private TableColumn colAmount;
    @javafx.fxml.FXML
    private Button btnApprove;
    @javafx.fxml.FXML
    private TextArea txtGMRemarks;
    @javafx.fxml.FXML
    private Label lblPurpose;
    @javafx.fxml.FXML
    private Label lblDate;
    @javafx.fxml.FXML
    private TableColumn colDate;
    @javafx.fxml.FXML
    private Label lblDepartment;
    @javafx.fxml.FXML
    private Label lblInvoiceId;
    @javafx.fxml.FXML
    private Label lblStatusMessage;
    @javafx.fxml.FXML
    private Button btnReject;
    @javafx.fxml.FXML
    private TableColumn colInvoiceId;
    @javafx.fxml.FXML
    private Label lblAmount;
    @javafx.fxml.FXML
    private Label lblFinanceRemarks;
    @javafx.fxml.FXML
    private TableColumn colDepartment;
    @javafx.fxml.FXML
    private TableColumn colStatus;

    public void DashboardBack(ActionEvent actionEvent) {
        switchScene("GMDashboard-view.fxml", actionEvent);

    }

    private void switchScene(String fxmlFile, ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) tblPendingInvoices.getScene().getWindow();
            stage.setTitle("Hello!");
            stage.setScene(scene);
            stage.show();
            // Optional: show an Alert here instead of only printing
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
