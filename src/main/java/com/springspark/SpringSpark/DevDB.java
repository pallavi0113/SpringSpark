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

//you can make it lossly coupled by using configration part changes in the application property and
// also make the environment variable in  th run time enviroment make it configuration in the capital latter and make it loosly
// coupled
