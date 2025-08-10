package com.example;


import java.util.ArrayList;
import java.util.List;

public class Student extends User{
   private String address;
    private Gender gender;
    private Wallet balance;
    private List<Course> enrolledCourses;

    public Student(){}
    public Student(String userName, String password, String dateOfBirth, String address) {
        super(userName, password, dateOfBirth);
        this.address = address;
        this.enrolledCourses=new ArrayList<>();
        this.balance=new Wallet();
    }
    public String getUsername(){
        return username;
    }

    public void enrollCourse(Course course){
        course.enrolledstudents.add(this);
        enrolledCourses.add(course);
        Wallet.transfer(this,course);
    }

    public void submitAssignment(){
    }
   @Override
public String toString() {
    return super.toString() + 
           ", address='" + address + '\'' +    
           ", gender=" + gender +
           ", balance=" + balance +
           ", enrolledCourses=" + enrolledCourses +
           '}';
}


    public void viewWalletBalance(){
        System.out.println("Your Balance is : " + balance.getBalance());
    }


    public List<Course> ViewEnrolledCourses() {
        return enrolledCourses;
    }

    public Wallet getBalance() {
        return balance;
    }

    public void chargeMyWallet(double amount){
        balance.deposit(amount);
    }
}












