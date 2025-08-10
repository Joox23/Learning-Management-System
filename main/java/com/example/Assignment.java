package com.example;
import java.time.LocalDate;
import java.util.Date;
public class Assignment {
    private String title;
    private String description;
    private LocalDate dueDate;
    private double maxScore;
    private double studentScore;
    private boolean submitted;
    

    public Assignment(String title, String description, String dueDate, double maxScore) {
        this.title = title;
        this.description = description;
        this.dueDate = LocalDate.parse(dueDate);
        this.maxScore = maxScore;
    }
    

    public void submitAssignment() {
        this.submitted = true;
    }
    
    public void gradeAssignment(double score) {
        if (score >= 0 && score <= maxScore) {
            this.studentScore = score;
       }
    }

}
