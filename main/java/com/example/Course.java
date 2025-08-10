package com.example;


//import jdk.jfr.Category;
import java.util.List;
import java.util.ArrayList;


public class Course {
    private String name;
    private String code ;
    private Category category;
    private double   price;
    private Instructor instructor ;
    public List<Student> enrolledstudents;
    private  List<Assignment> assignments;

    public Course(){}
    public Course(String name,String code ,Category category,double price ,Instructor instructor ) {
        this.name = name;
        this.code = code; 
        this.category = category;
        this.price = price;
        this.instructor = instructor;
        this.enrolledstudents = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }

    public void enrollstudent(Student student ){
        enrolledstudents.add(student );
    }
    public void removestudent(Student student){
        enrolledstudents.add(student);
}
    public List<Student> getEnrolledStudents(){
        return enrolledstudents;
    }
    @Override
public String toString() {
    return "Course{" +
            "name='" + name + '\'' +
            ", code='" + code + '\'' +
            ", category='" + category + '\'' +
            ", price=" + price +
            ", instructor=" + instructor +
            ", enrolledStudents=" + enrolledstudents +
            ", assignments=" + assignments +
            '}';
}
    public String getName(){
        return name;
    }

//CRUD
    //create assignment
    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }
        //read assignment
    public List<Assignment> getAssignment () {
            return assignments;
         }//return array of list after adding assignment ;}
            //update assignment or set assignment in certain index

    public void updateAssignment ( int index, Assignment assignment1 ){
                if (index >= 0 && index < assignments.size()) {
                    assignments.set(index, assignment1);
                }
            }
            //delete assignment i set
    public void deleteAssignment ( int index ){
                if (index >= 0 && index < assignments.size()) {
                    assignments.remove(index);
                }
            }

    public double getPrice() {
        return price;
    }

    public Instructor getInstructor() {
        return instructor;
    }
}


    



