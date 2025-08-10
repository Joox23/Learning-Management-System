package com.example;
import java.util.ArrayList;
import java.util.List;

public class Database {
    public static List<Student> students = new ArrayList<>();
    public static List<Instructor> instructors = new ArrayList<>();
    public static List<Admin> admins = new ArrayList<>();
    public static List<Course> courses = new ArrayList<>();
    public static List<Assignment> assignments = new ArrayList<>();
    public static List<Category> categories = new ArrayList<>();
    public static Course getCourseByName(String name, List<Course> courses) {
    for (Course course : courses) {
        if (course.getName().equalsIgnoreCase(name)) {
            return course;
        }
    }
    return null; 
    }
    public static Student getStudentByName(String name, List<Student> students) {
    for (Student student : students) {
        if (student.getUsername().equalsIgnoreCase(name)) { 
            return student;
        }
    }
    return null;
    }
    public static Instructor getInstructorByName(String name) {
    for (Instructor instructor : instructors) {  
        if (instructor.getUsername().equalsIgnoreCase(name)) {
            return instructor;
        }
    }
    return null;
}

    public static Student stringToStudent(String username){
        for(int i=0;i<students.size();i++)
            if (username.equals(students.get(i).getUsername()))
                return students.get(i);
        return null;

    }

    public static Instructor stringToInstructor(String username) {
        for (int i = 0; i < instructors.size(); i++) {
            if (username.equals(instructors.get(i).getUsername()))
                return instructors.get(i);
        }
        return null;
    }

    public static Admin stringToAdmin(String username) {
        for (int i = 0; i < admins.size(); i++) {
            if (username.equals(admins.get(i).getUsername()))
                return admins.get(i);
        }
        return null;
    }
    public static Category stringToCategory(String name) {
        for (int i = 0; i < categories.size(); i++) {
            if (name.equals(categories.get(i).getName()))
                return categories.get(i);
        }
        return null;
    }

    public static Course stringtoCourse(String name){
        for (int i = 0; i < courses.size(); i++) {
            if (name.equals(courses.get(i).getName()))
                return courses.get(i);
        }
        return null;
    }

       
}



