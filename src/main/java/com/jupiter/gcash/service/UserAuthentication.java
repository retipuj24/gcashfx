package com.jupiter.gcash.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jupiter.gcash.model.User;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;



public class UserAuthentication {   
    private static List<User> users = new ArrayList<>();
    
    public UserAuthentication() {
        // users = new ArrayList<>();
        // users.add(new User("John Doe", "john@example.com", "1234567890",1234));
    }

    public User registration(String email, String phoneNumber, String fullname, String pin) {
        MediaType JSON = MediaType.get("application/json; charset=utf-8");
        User newUser = new User();
        if(EmailValidator.isValidEmail(email) && PhoneValidator.isValid(phoneNumber)) {
            String createUserUrl = "http://localhost:8080/api/createUser";
            OkHttpClient client = new OkHttpClient();
            String serializedJson = "";   
            ObjectMapper mapper = new ObjectMapper();
            newUser = new User();
            newUser.setEmail(email);
            newUser.setPhoneNumber(phoneNumber);
            newUser.setName(fullname);
            newUser.setPin(pin);
            System.out.println(newUser);
            try {
                serializedJson = mapper.writeValueAsString(newUser);
                // System.out.println(serializedJson);
            } catch (JsonProcessingException e1) { e1.printStackTrace();}
            System.out.println(serializedJson);

            RequestBody rqBody = RequestBody.create(JSON, serializedJson);
            Request request = new Request.Builder()
                .url(createUserUrl)
                .post(rqBody)
                .build();
                // 3. Execute the call
                try (Response response = client.newCall(request).execute()) {
                    System.out.println(response.body().string());           
                } catch (Exception e1) { e1.printStackTrace();  }  
            }
        return newUser;    
    }


    



    public User login(String emailOrNumInput, String pin) {
        users.clear();
        String url = "";
        if(EmailValidator.isValidEmail(emailOrNumInput)){
            url =  "http://localhost:8080/api/users/email/" + emailOrNumInput.trim();
        }else if(PhoneValidator.isValid(emailOrNumInput)){
            url =  "http://localhost:8080/api/users/phoneNumber/" + emailOrNumInput.trim();
        }
        System.out.println(url);
        // String url =  "http://localhost:8080/api/users/email/" + email.trim();
        User user = new User();   
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(url)
                .build();
        try (Response response = client.newCall(request).execute()){
            String body = response.body().string();
            // System.out.println(body);
            ObjectMapper mapper = new ObjectMapper();
            user = mapper.readValue(body, User.class);
            System.out.println("USER: " +user);
            if (user.getPin().equals(pin)) {     
                users.add(user);   
            }
            // System.out.println("List<User> users.size : " + users.size());
            // System.out.println(user);
            // GcashFxApplication.currentUser.add(user);
        } catch (IOException ex ) { ex.printStackTrace();}
        
        if(user.equals(null)){
            System.out.println("Not registered!");
        }
        return user;
    }

    public void logout() {
        users.clear();
    }

    public String changePin(User user, String newPin) {
        String successMsg = "PIN updated successfully.";
        String failedMsg = "Failed to update PIN.";
        
        // User user = new User(); 
        if(users.size()> 0){
            user = users.get(0);
            boolean num = NumericValidator.isNumeric(newPin);
            if((!user.getPin().equals(newPin) && newPin.length() == 4) && num){
                user.setPin(newPin);
                System.out.println("-999- "+user);
            
                // update the database
                MediaType JSON = MediaType.get("application/json; charset=utf-8");
                String updateUserUrl = "http://localhost:8080/api/users/"+ user.getId();
                
                ObjectMapper mapper = new ObjectMapper();
                String serializedJson = "";
                    try {
                        serializedJson = mapper.writeValueAsString(user);
                    } catch (JsonProcessingException e1) { e1.printStackTrace();}
                System.out.println(serializedJson);

                OkHttpClient client = new OkHttpClient();
                // 1. Create the request body
                RequestBody body = RequestBody.create(JSON, serializedJson);
                
                // 2. Build the request
                Request request = new Request.Builder()
                    .url(updateUserUrl)
                    .put(body)
                    .build();
                // 3. Execute the call
                    try (Response response = client.newCall(request).execute()) {
                        System.out.println(response.body().string());           
                    } catch (Exception e1) { e1.printStackTrace();  }    
            
            }else{
                System.out.println("Nothing to change");
            }
        }
        return "";

    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }


    public static void main(String[] args) {
        UserAuthentication ua = new UserAuthentication();
        ua.registration("abc@alphabet.com", "+631235557890",    "Roman Alphabet", "1234");
        String email ="abc@alphabet.com";
        String pin = "1234";
        if(EmailValidator.isValidEmail(email)){
            User user = ua.login(email,pin);
            System.out.println(user);
        }else{
            System.out.println("Not valid email");
        }
        // User user = ua.login(email,pin);
        // System.out.println(user);
        // UserAuthentication authService = new UserAuthentication();
        // User  user = authService.login("retipuj24@gmail.com", "1234")
        //
        // System.out.println(user);
        // authService.changePin(user, "7777");
        // System.out.println();

        // authService.users.add(new User("John Doe", "john@example.com", "1234567890", 1234));

        // Test cases
        // System.out.println(authService.login("jane@example.com", 5678));
        // authService.registration(new User("Jane Doe", "jane@example.com", "0987654321", 5678)); 
        // System.out.println(authService.users.get(0));
        // System.out.println(authService.login("jane@example.com", 5678));
        // authService.changePin(authService.users.get(0), 4321);
        // System.out.println(authService.users.get(0).getPin());
        // for (User user : authService.users) {
        //     System.out.println(user.getName() + " - " + user.getEmail() + " - " + user.getPhoneNumber() + " - " + user.getPin());
        // }
        // User user2 = new User();
        // user2.setEmail("retipuj24@gmail.com");
        // user2.setPhoneNumber("9913276316");
        // user2.setName("Retipuj Ilipac");
        // user.setPin("1234");
        // authService.changePin(user, "3421");

        // System.out.println(user);
        // UserService userService= new UserService();
        // userService.saveUser(user);
        // authService.registration(user);
        
    }
}

