package com.jupiter.gcash.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.jupiter.gcash.GcashFxApplication;
import com.jupiter.gcash.model.Balance;
import com.jupiter.gcash.model.Transaction;
import com.jupiter.gcash.model.User;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class CashIn {
    // private Balance balance;
    
    public CashIn() {
    
    }


    public void cashIn(BigDecimal amount, Balance balance, User user){

        Long balanceId = balance.getId();
    
        balance.setAmount(balance.getAmount().add(amount));    
        Transaction transaction = new Transaction();
        transaction.setName(user.getName());
        transaction.setAccountId(user.getId());
        transaction.setDate(LocalDate.now());
        transaction.setTransferFromId(user.getId());
        transaction.setTransferToId(user.getId());
        transaction.setAmount(amount);
        System.out.println(transaction);

        // update the database
        MediaType JSON = MediaType.get("application/json; charset=utf-8");
        
        String updateBalanceUrl = "http://localhost:8080/api/balance/"+ balanceId;
                System.out.println(updateBalanceUrl);
        ObjectMapper mapper = new ObjectMapper();
        // String serializedJson = "";
        String updateBalandeSerializedJson = "";
        String saveTransactionSerializedJson = "";
            try {
                updateBalandeSerializedJson = mapper.writeValueAsString(balance);
                // saveTransactionSerializedJson = mapper.writeValueAsString(transaction);
            } catch (JsonProcessingException e1) { e1.printStackTrace();}
            // System.out.println("serialized json: " + serializedJson);
        OkHttpClient client = new OkHttpClient();
        // 1. Create the request body
        RequestBody updateBalanceBody = RequestBody.create(JSON, updateBalandeSerializedJson);
        // 2. Build the request
        Request updateBalanceRequest = new Request.Builder()
            .url(updateBalanceUrl)
            .put(updateBalanceBody)
            .build();
        // 3. Execute the call
            try (Response response = client.newCall(updateBalanceRequest).execute()) {
                System.out.println(response.body().string());           
            } catch (Exception e1) { e1.printStackTrace();  }    

        // save the transaction information
        
            mapper.findAndRegisterModules();
            String createTransactionUrl = "http://localhost:8080/api/transactions/createTransaction";
            try {
                saveTransactionSerializedJson = mapper.writeValueAsString(transaction);
            } catch (JsonProcessingException e1) { e1.printStackTrace();}
        RequestBody saveTransactionBody = RequestBody.create(JSON, saveTransactionSerializedJson);
        Request saveTransactionRequest = new Request.Builder()
            .url(createTransactionUrl)
            .post(saveTransactionBody)
            .build();
            // 3. Execute the call
            try (Response response = client.newCall(saveTransactionRequest).execute()) {
                System.out.println(response.body().string());           
            } catch (Exception e1) { e1.printStackTrace();  } 
    }

    

   
    public static void main(String[] args) {
        UserAuthentication ua = new UserAuthentication();
        String email= "retipuj24@gmail.com";
        String pin = "1234";
        User user = ua.login(email, pin);
        CheckBalance cb = new CheckBalance();
        Balance balance = cb.checkBalance(user.getId());
        System.out.println("cccccc" + balance);
        CashIn ci = new CashIn();
        ci.cashIn(new BigDecimal(200.00), balance, user);



        

    }


    /**
     * 
     * // 1. Create a single client (Ideally a singleton or static instance)
val client = OkHttpClient()

// 2. Reuse it for an Update/Put request
val updateRequest = Request.Builder()
    .url("https://yourdomain.com")
    .put(requestBody) // or .patch(requestBody)
    .build()

client.newCall(updateRequest).execute() // or .enqueue(...) for async

// 3. Reuse the same client for a Delete request
val deleteRequest = Request.Builder()
    .url("https://yourdomain.com")
    .delete()
    .build()

client.newCall(deleteRequest).execute()

     * 
     * 
     */
        
}
