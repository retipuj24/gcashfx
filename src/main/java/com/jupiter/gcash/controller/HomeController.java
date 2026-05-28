package com.jupiter.gcash.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.jupiter.gcash.GcashFxApplication;
import com.jupiter.gcash.model.Balance;
import com.jupiter.gcash.model.Transaction;
import com.jupiter.gcash.model.User;
import com.jupiter.gcash.service.CheckBalance;
import com.jupiter.gcash.service.UserAuthentication;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

public class HomeController implements Initializable{

    private List<User> users;
    private static Balance balance;
    private List<Transaction> transactions;

    @FXML
    Label lblWelcome;
    @FXML
    Label lblBalance;
    @FXML
    Label lblUser;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        users = new ArrayList<>();
        balance = new Balance();
        transactions = new ArrayList<>();
        
        onLoad();
    }

    
    public void onLoad(){
        UserAuthentication userAuth = new UserAuthentication();
        users = userAuth.getUsers();
        if(users.size() > 0){
            User user = users.get(0);
            lblWelcome.setText("Welcome, " + user.getName());

            balance = new CheckBalance().checkBalance(user.getId());
            BigDecimal amount = balance.getAmount();
            BigDecimal displayValueAmount = amount.setScale(2, RoundingMode.HALF_UP);
            lblBalance.setText(lblBalance.getText() + " " + displayValueAmount.toString());


            String userProfile= "\nAccount Name: " + user.getName()+ 
                            "\nAccount ID: " + user.getId() +
                            "\nPhoneNumber: " + user.getPhoneNumber() + 
                             "\nEmail: " + user.getEmail();
            lblUser.setText(userProfile);

        }
        // System.out.println("&&&& ");
    }

}
