package org.example;

public class Student extends Person {
    private final String courseName;
    private final double grade;

    public Student(int id, String name, String courseName, double grade) {
        super(id, name);
        this.courseName = courseName;
        this.grade = grade;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getGrade() {
        return grade;
    }

    @Override
    public void printDetails() {
        System.out.println("Student ID: " + getId() + " | Name: " + getName() + " | Course: " + courseName + " | Grade: " + grade);
    }
}