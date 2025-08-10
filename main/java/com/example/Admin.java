package com.example;

import java.time.LocalDate;
import java.util.List;

public class Admin extends User{
    privateing role;
    private int workingHours;

    public Admin(){}
    public Admin(String username, String password, String dateOfBirth, String role, int workingHours) {
        super(username, password, dateOfBirth);
        this.role = role;
        this.workingHours = workingHours;
    }
    public static void viewAllCourses(){
        for(int i=0;i<Database.courses.size();i++){
            System.out.println(Database.courses.get(i).toString());
        }
    }

    public void viewAllStudents(){
        for(int i=0;i<Database.students.size();i++){
            System.out.println(Database.students.get(i).getUsername());
        }
    }

    public void viewAllInstructors(){
        for(int i=0;i<Database.instructors.size();i++){
            System.out.println(Database.instructors.get(i).getUsername());
        }
    }

    public void createCourse(String name, String code , String category, double price , String instructor){
        Database.courses.add(new Course(name,code,Database.stringToCategory(category),price,Database.stringToInstructor(instructor)));
    }

    public void addNewInstructor(String username, String password,String specialization, String dateOdBirth){
        Database.instructors.add(new Instructor(username, password, specialization, dateOdBirth));
    }

    public void addNewStudent(String username, String password, String dateOfBirth, String address){
        Database.students.add(new Student(username,password,dateOfBirth,address));
    }

    public void addTeachingCourseToInstructor(String inst,String course)
    {
        Database.stringToInstructor(inst).coursesTeaching.add(Database.stringtoCourse(course));
    }

    //missing error handling if the user didn't enter male or female
    //missing error handling if the user entered wrong date format

}
