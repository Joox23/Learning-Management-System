package com.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Instructor extends User {
    private  String specialization;
    private Wallet balance;
    public List<Course> coursesTeaching;

    public Instructor(){}

    public Instructor(String username, String password,String specialization, String dateOdBirth) {
        super(username, password, dateOdBirth);
        this.specialization = specialization;
        this.coursesTeaching=new ArrayList<>();
        this.balance=new Wallet();
    }
    public void viewCoursesTeaching(){
        for ( Course course : coursesTeaching) {
            System.out.println(course.getName());
        }
    }
    public void creatAssignment(String title, String description, String dueDate, double maxScore){
        Assignment assignment = new Assignment(title ,  description, dueDate,  maxScore);
        System.out.printf("Assignment : %s has been created ", title);
    }
    public void gradeAssignment(double grade, Assignment assignment){
        assignment.gradeAssignment(grade);
    }
    public void viewEnrolledStudents(Course course){
        for(Student student : course.getEnrolledStudents()){
            System.out.println(student.getUsername());
        }

    } 
    public void vieAvailableCourses(){
        for ( Course course : Database.courses) {
            System.out.println(course);
        }
    }
    public void viewWalletBalance(){
        System.out.println("Your Balance is : " + balance.getBalance());
    }
    @Override
public String toString() {
    return super.toString() + 
           ", specialization='" + specialization + '\'' +   
           ", balance=" + balance +
           ", coursesTeaching=" + coursesTeaching +
           '}';
}

    public Wallet getBalance() {
        return balance;
    }

}
