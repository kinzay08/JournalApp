package com.example.demo.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;
@Document(collection = "users")
public class User {
    @Id
    private String Id;
    @NotBlank
    private String name;
    @Email @NotBlank
    private String email;
    @NotBlank @Size( min = 6)
    private String password;

    public User() {
        System.out.println("This is a default Constructor");
    }
    public User(String Id , String name , String email , String password){
        this.Id = Id;
        this.name = name;
        this.email = email ;
        this.password = password;
    }

    public @Email @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@Email @NotBlank String email) {
        this.email = email;
    }

    public @NotBlank @Size(min = 6) String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank @Size(min = 6) String password) {
        this.password = password;
    }

    public @NotBlank String getName() {
        return name;
    }

    public void setName(@NotBlank String name) {
        this.name = name;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }
}
