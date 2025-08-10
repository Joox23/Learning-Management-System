package com.example;

public class Validation {
    public static boolean checkLoginStudent(String username,String password,Student std){
        if(std.getUsername().equals(username) && std.getPassword().equals(password))
            return true;
        return false;
    }

    public static boolean checkLoginAdmin(String username, String password, Admin adm) {
        if(adm.getUsername().equals(username) && adm.getPassword().equals(password))
            return true;
        return false;
    }

    public static boolean checkLoginInstructor(String username, String password, Instructor inst) {
        if(inst.getUsername().equals(username) && inst.getPassword().equals(password))
            return true;
        return false;
    }


    public static boolean checkBalance(double price,double balance)
    {
        if(balance>=price) return true;
        return false;
    }
    public static boolean checkAvailableCourses(String courseName){
        boolean flag;
        for (int i=0;i<Database.courses.size();i++){
            if(Database.courses.get(i).getName().equals(courseName))
                return true;
        }
        return false;
    }
}
