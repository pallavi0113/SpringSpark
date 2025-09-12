package com.springspark.SpringSpark;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DBService {
   // @Autowired
     final private DB db;

    public DBService(DB db) {
        this.db = db;
    }
     // It is ggod practice to use always construction that help
    // you to make it final in autowired you cant make it final
    String getData(){
        return db.getData();
    }
}
