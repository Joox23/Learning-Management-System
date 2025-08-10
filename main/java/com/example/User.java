package com.example;

import java.time.LocalDate;

public class User {
    protected String username;
    protected String password;
    protected LocalDate dateOfBirth; 
    protected int age;

    public User() {
    }

    public User(String username, String password, String dateOfBirth) {
        this.username = username;
        this.password = password;
        this.dateOfBirth = LocalDate.parse(dateOfBirth);
    }
    @Override
    public String toString() {
    return "User{" +
           "username='" + username + '\'' +
           ", dateOfBirth=" + dateOfBirth +
           ", age=" + age +
           '}';
}
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }

    public void login(){}
    public void logout(){}
}
