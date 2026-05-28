package com.jupiter.gcash.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.jupiter.gcash.GcashFxApplication;
import com.jupiter.gcash.model.User;
import com.jupiter.gcash.service.EmailValidator;
import com.jupiter.gcash.service.PhoneValidator;
import com.jupiter.gcash.service.UserAuthentication;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class LoginController {
    @FXML
    private TextField txtEmailNum;
    @FXML
    private PasswordField pfPin;
    @FXML
    private Hyperlink hyperlink;
    

    @FXML
    private void btnLogin(ActionEvent e){
        // System.out.println("Login Button Clicked!");
        String emailNum = txtEmailNum.getText().trim();
        String pin = pfPin.getText().trim();
        if(EmailValidator.isValidEmail(emailNum) || PhoneValidator.isValid(emailNum)){
            User user = new UserAuthentication().login(emailNum, pin);
            // System.out.println("xxx " + user);
            try {
                GcashFxApplication.setRoot("home");
            } catch (IOException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
        }else{
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Information Dialog");
            alert.setHeaderText("Error Loging in..");
            alert.setContentText("Please verify your input!");

            alert.showAndWait();
        }



        
    }

    @FXML
    public void hyperlinkClicked(ActionEvent e){
        System.out.println("Hyperlink Clicked!");
        try {
            GcashFxApplication.setRoot("registration");
        } catch (IOException e2) {
            // TODO Auto-generated catch block
            e2.printStackTrace();
        }
    }

    
}
