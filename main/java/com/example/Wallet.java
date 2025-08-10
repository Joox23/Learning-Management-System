package com.example;

public class Wallet {
    private double balance;

    public Wallet(){}
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
        }
    }
    
    public boolean transfer(String accountNumber, double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public static void transfer(Student std, Course C) {
            std.getBalance().balance -= C.getPrice();
            C.getInstructor().getBalance().balance+=C.getPrice();
    }

    public static boolean checkBalance(Student std, Course C)
    {
        return std.getBalance().balance>=C.getPrice();
    }


    
    public double getBalance() {
        return balance;
    }


}







