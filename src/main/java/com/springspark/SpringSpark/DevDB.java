package com.springspark.SpringSpark;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DevDB implements DB{
    public String getData(){
        return "Dev Data";
    }
}
