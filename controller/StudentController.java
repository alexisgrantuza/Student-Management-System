package com.studentmanagement.controller;

import com.studentmanagement.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller class for managing student data and business logic.
 */
public class StudentController {
    private List<Student> students;
    
    public StudentController() {
        this.students = new ArrayList<>();
    }
    
    /**
     * Adds a new student to the system.
     * @param student The student to add
     * @return true if added successfully, false if student with same ID exists
     */
    public boolean addStudent(Student student) {
        if (student == null || studentExists(student.getId())) {
            return false;
        }
        return students.add(student);
    }
    
    /**
     * Updates an existing student's information.
     * @param student The updated student information
     * @return true if updated successfully, false if student not found
     */
    public boolean updateStudent(Student student) {
        if (student == null) {
            return false;
        }
        
        int index = students.indexOf(student);
        if (index != -1) {
            students.set(index, student);
            return true;
        }
        return false;
    }
    
    /**
     * Deletes a student from the system.
     * @param studentId The ID of the student to delete
     * @return true if deleted successfully, false if student not found
     */
    public boolean deleteStudent(int studentId) {
        return students.removeIf(s -> s.getId() == studentId);
    }
    
    /**
     * Searches for students by ID or name.
     * @param query The search query (can be ID or name)
     * @return List of matching students
     */
    public List<Student> searchStudents(String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>(students);
        }
        
        String lowerQuery = query.toLowerCase();
        return students.stream()
            .filter(s -> String.valueOf(s.getId()).contains(lowerQuery) || 
                        s.getName().toLowerCase().contains(lowerQuery))
            .collect(Collectors.toList());
    }
    
    /**
     * Gets all students in the system.
     * @return List of all students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    /**
     * Gets a student by ID.
     * @param id The student ID
     * @return The student if found, null otherwise
     */
    public Student getStudentById(int id) {
        return students.stream()
            .filter(s -> s.getId() == id)
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Checks if a student with the given ID exists.
     * @param id The student ID to check
     * @return true if a student with the ID exists, false otherwise
     */
    public boolean studentExists(int id) {
        return students.stream().anyMatch(s -> s.getId() == id);
    }
}
