package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "/JournalEntry")
public class JournalEntry {
    @Id
    private String Id;
    private String title;
    private String message;
    private String userEmail;

    public JournalEntry() {
        System.out.println("This is a default constructor");
    }

    public JournalEntry(String Id , String title , String message) {
        this.Id = Id;
        this.title = title;
        this.message = message;

    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }


}
