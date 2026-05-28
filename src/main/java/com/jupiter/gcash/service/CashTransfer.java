package com.jupiter.gcash.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jupiter.gcash.model.Balance;
import com.jupiter.gcash.model.Transaction;
import com.jupiter.gcash.model.User;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class CashTransfer{
    // private Balance balance;

    public CashTransfer() {
    }


    public CashTransfer(User fromUser) {
    }

    public void cashTransfer(BigDecimal transferAmount, User fromUser, User toUser) {
        
        Balance fromUserBalance = new CheckBalance().checkBalance(fromUser.getId());
        Balance toUserBalance = new CheckBalance().checkBalance(toUser.getId());
        System.out.println(fromUserBalance);
        System.out.println(toUserBalance);
        BigDecimal fromUserAmount = fromUserBalance.getAmount();
        // BigDecimal value2 = amount;

        
        // boolean isGreater = fromUserAmount.compareTo(transferAmount) > 0;
        // System.out.println(isGreater);
        if(fromUserAmount.compareTo(transferAmount) > 0){
            System.out.println("greater than the balance");
            //get the amount needed for transfer
            fromUserBalance.setAmount(fromUserBalance.getAmount().subtract(transferAmount));
            // set the transfer amount to user
            toUserBalance.setAmount(toUserBalance.getAmount().add(transferAmount));
            // update the database
            MediaType JSON = MediaType.get("application/json; charset=utf-8");
            
            String updateBalanceUrl = "http://localhost:8080/api/balance/"+ fromUserBalance.getId();
                    System.out.println(updateBalanceUrl);
            ObjectMapper mapper = new ObjectMapper();
            // String serializedJson = "";
            String updateBalandeSerializedJson = "";
            // String saveTransactionSerializedJson = "";
            try {
                updateBalandeSerializedJson = mapper.writeValueAsString(fromUserBalance);
                // saveTransactionSerializedJson = mapper.writeValueAsString(transaction);
            } catch (JsonProcessingException e1) { e1.printStackTrace();}
            // System.out.println("serialized json: " + updateBalandeSerializedJson);
            OkHttpClient client = new OkHttpClient();
            // 1. Create the request body
            RequestBody updateBalanceBody = RequestBody.create(JSON, updateBalandeSerializedJson);
            // System.out.println(updateBalanceBody);
            // 2. Build the request
            Request updateBalanceRequest = new Request.Builder()
                .url(updateBalanceUrl)
                .put(updateBalanceBody)
                .build();
            // 3. Execute the call
            try (Response response = client.newCall(updateBalanceRequest).execute()) {
                System.out.println(response.body().string());           
            } catch (Exception e1) { e1.printStackTrace();  }    
            // update the balance of recipient
            updateBalanceUrl = "http://localhost:8080/api/balance/"+ toUserBalance.getId();
            System.out.println(updateBalanceUrl);
            mapper = new ObjectMapper();
            // String serializedJson = "";
            updateBalandeSerializedJson = "";
            // String saveTransactionSerializedJson = "";
            try {
                updateBalandeSerializedJson = mapper.writeValueAsString(toUserBalance);
                // saveTransactionSerializedJson = mapper.writeValueAsString(transaction);
            } catch (JsonProcessingException e1) { e1.printStackTrace();}
            // System.out.println("serialized json: " + updateBalandeSerializedJson);
            client = new OkHttpClient();
            // 1. Create the request body
            updateBalanceBody = RequestBody.create(JSON, updateBalandeSerializedJson);
            // System.out.println(updateBalanceBody);
            // 2. Build the request
            updateBalanceRequest = new Request.Builder()
                .url(updateBalanceUrl)
                .put(updateBalanceBody)
                .build();
            // 3. Execute the call
            try (Response response = client.newCall(updateBalanceRequest).execute()) {
                System.out.println(response.body().string());           
            } catch (Exception e1) { e1.printStackTrace();  }    
            
            // save the transaction information
            // Long balanceId = balance.getId();
            // balance.setAmount(balance.getAmount().subtract(amount));    
            Transaction transaction = new Transaction();
            transaction.setName(toUser.getName());
            transaction.setAccountId(toUser.getId());
            transaction.setDate(LocalDate.now());
            transaction.setTransferFromId(fromUser.getId());
            transaction.setTransferToId(toUser.getId());
            transaction.setAmount(transferAmount);
            // System.out.println(transaction);

            mapper.findAndRegisterModules();
            String saveTransactionSerializedJson = "";
            // saveTransactionSerializedJson = mapper.writeValueAsString(transaction);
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
                System.out.println(response.body().string()+ "\n");           
            } catch (Exception e1) { e1.printStackTrace();  } 
        System.out.println("http://localhost:8080/api/transactions/" + toUser.getId());
        }
    }

    

   
    public static void main(String[] args) {
        UserAuthentication ua = new UserAuthentication();
        String email= "retipuj24@gmail.com";
        String pin = "1234";
        User user = ua.login(email, pin);
        
        // CheckBalance cb = new CheckBalance();
        // Balance balance = cb.checkBalance(user.getId());
        // System.out.println("cccccc" + balance);
        // CashIn ci = new CashIn();
        // ci.cashIn(new BigDecimal(200.00), balance, user);

        UserAuthentication ua2 = new UserAuthentication();
        User userToReceive = ua2.login("john.doe@example.com", "1234");
        // System.out.println(userToReceive);

        CashTransfer ct = new CashTransfer();
        ct.cashTransfer(new BigDecimal(25), user, userToReceive);

        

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
