package com.luxora.luxora.dto;

public class SignRequest {
    private String name;
    private String email;
    private String password;

    // 1. Default Constructor (Jackson ke liye zaroori hai)
    public SignRequest() {
    }

    // 2. All Arguments Constructor (Optional, helpful for testing)
    public SignRequest(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // 3. Getters and Setters (Data flow ke liye zaroori hain)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}