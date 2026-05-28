package com.jupiter.gcash.controller;

import com.jupiter.gcash.model.User;
import com.jupiter.gcash.service.EmailValidator;
import com.jupiter.gcash.service.PhoneValidator;
import com.jupiter.gcash.service.UserAuthentication;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class RegistrationController {
    
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtPhoneNumber;
    @FXML
    private TextField txtPin1;
    @FXML
    private TextField txtPin2;
    @FXML
    private Button btnRegister;

    @FXML
    private void btnRegister(ActionEvent e){
        System.out.println("Register Button Clicked!");
        String fullName = txtName.getText().trim();
        String email = "";
        String phoneNumber = "";
        String pin1 = txtPin1.getText().trim();
        String pin2 =  txtPin2.getText().trim();
        String verifiedPin = pin1.equals(pin2)? pin1 : null; 


        if(EmailValidator.isValidEmail(txtEmail.getText().trim())){
            email = txtEmail.getText().trim();
        }
        if(PhoneValidator.isValid(txtPhoneNumber.getText().trim())){
            phoneNumber = txtPhoneNumber.getText().trim();
        }

        User user = new UserAuthentication().registration(email, phoneNumber, fullName, verifiedPin);
        System.out.println(user);
        // btnRegister.setDisable(true);
    }
    
}
