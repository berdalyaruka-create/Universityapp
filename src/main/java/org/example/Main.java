package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== UNIVERSITY APP START ===");

        // 1. Initialize Database
        DatabaseManager db = new DatabaseManager();

        // 2. Save mock data
        db.saveStudent(new Student(101, "Anna Nowak", "Zwinne Metodyki", 4.5));
        db.saveStudent(new Student(102, "Jan Kowalski", "Bazy Danych", 3.0));
        db.saveStudent(new Student(103, "Piotr Zielinski", "Zwinne Metodyki", 5.0));

        // 3. Test Network and JSON
        NetworkManager network = new NetworkManager();
        System.out.println("\nChecking network connection...");
        String rawData = network.fetchFakeUniversityData();
        System.out.println("Response from server received successfully!");

        Student studentFromJson = network.parseStudentFromJson(rawData);
        db.saveStudent(studentFromJson);

        // 4. Read all data from Database
        List<Student> allStudents = db.getAllStudents();

        System.out.println("\n=== ALL STUDENTS FROM DATABASE ===");
        allStudents.forEach(Student::printDetails);

        // 5. Stream API and Lambdas filtering
        System.out.println("\n=== STREAM: Students from 'Zwinne Metodyki' with grade >= 4.5 ===");
        allStudents.stream()
                .filter(s -> s.getCourseName().equals("Zwinne Metodyki"))
                .filter(s -> s.getGrade() >= 4.5)
                .forEach(s -> System.out.println("Top Student: " + s.getName() + " (Grade: " + s.getGrade() + ")"));
    }
}