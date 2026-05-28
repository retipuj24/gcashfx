package com.jupiter.gcash.adapter;

import com.jupiter.gcash.model.User;

import javafx.beans.property.LongProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.adapter.JavaBeanStringPropertyBuilder;

public class UserWrapper {
    private User user;
    private StringProperty idProperty;
    private StringProperty nameProperty;
    private StringProperty emailProperty;
    private StringProperty phoneNumberProperty;
    private StringProperty pinProperty;
    

    public UserWrapper(User user) {
        this.user = user;
        // this.user.get;
        try {
            // Wraps the 'name' getter/setter into a JavaFX StringProperty
            //id
            this.idProperty = JavaBeanStringPropertyBuilder.create()
                .bean(this.user)
                .name("id")
                .build();
            //name
            this.nameProperty = JavaBeanStringPropertyBuilder.create()
                .bean(this.user)
                .name("name")
                .build();
            //email
            this.emailProperty = JavaBeanStringPropertyBuilder.create()
                .bean(this.user)
                .name("email")
                .build();
            //phoneNumber
            this.phoneNumberProperty = JavaBeanStringPropertyBuilder.create()
                .bean(this.user)
                .name("phoneNumber")
                .build();
                
            //pin
            this.pinProperty = JavaBeanStringPropertyBuilder.create()
                .bean(this.user)
                .name("pin")
                .build();
                

        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }

    public StringProperty idProperty() {
        return idProperty;
    }
    public StringProperty nameProperty() {
        return nameProperty;
    }
    public StringProperty emailProperty() {
        return emailProperty;
    }
    public StringProperty phoneNumberProperty() {
        return phoneNumberProperty;
    }

    public StringProperty pinProperty() {
        return pinProperty;
    }
    

}
