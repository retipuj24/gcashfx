package com.jupiter.gcash.service;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jupiter.gcash.model.Balance;
import com.jupiter.gcash.model.User;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class CheckBalance {
    
    // private Balance balance;

    public CheckBalance() {
    }

    public Balance checkBalance(Long userId){
        Balance balance = new Balance();
        String url =  "http://localhost:8080/api/balance/userId/" + userId; 
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(url)
                .build();
        try (Response response = client.newCall(request).execute()){
            String body = response.body().string();
            // System.out.println(body);
            ObjectMapper mapper = new ObjectMapper();
            balance = mapper.readValue(body, Balance.class);
            // System.out.println("Balance : " + balance.toString());
        } catch (IOException ex ) { ex.printStackTrace();}
        return balance;        
    }

    public static void main(String[] args) {

            System.out.println("-------------------------------");
            UserAuthentication ua = new UserAuthentication();
            String email= "retipuj24@gmail.com";
            String pin = "1234";
            User user = ua.login(email, pin);
            System.out.println(user);
            
            System.out.println("-------------------------------");
            CheckBalance cb = new CheckBalance();
            Balance bal = cb.checkBalance(user.getId());
            System.out.println(bal);
            System.out.println("-------------------------------");
    


    }
}
