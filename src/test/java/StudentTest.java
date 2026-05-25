package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    public void testStudentCreation() {
        Student student = new Student(1, "Test Name", "IT", 4.5);

        assertEquals(1, student.getId());
        assertEquals("Test Name", student.getName());
        assertEquals("IT", student.getCourseName());
        assertEquals(4.5, student.getGrade(), 0.01);
    }
}