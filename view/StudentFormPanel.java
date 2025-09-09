package com.studentmanagement.view;

import com.studentmanagement.controller.StudentController;
import com.studentmanagement.model.Student;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Panel containing the student input form.
 */
public class StudentFormPanel extends JPanel {
    private final StudentController controller;
    private StudentTablePanel tablePanel;
    
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField courseField;
    
    private static final Color PRIMARY = new Color(70, 130, 180);
    private static final Color SUCCESS = new Color(50, 168, 82);
    private static final Color DANGER = new Color(220, 53, 69);
    
    public StudentFormPanel(StudentController controller) {
        this.controller = controller;
        initializeUI();
    }
    
    public void setTablePanel(StudentTablePanel tablePanel) {
        this.tablePanel = tablePanel;
    }
    
    private void initializeUI() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            new EmptyBorder(15, 15, 15, 15)
        ));
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(300, getHeight()));
        
        // Title
        JLabel titleLabel = new JLabel("Student Information");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Form fields
        idField = createFormField("Student ID");
        nameField = createFormField("Full Name");
        ageField = createFormField("Age");
        courseField = createFormField("Course");
        
        // Buttons
        JButton addButton = createButton("Add Student", SUCCESS, e -> addStudent());
        JButton updateButton = createButton("Update Student", PRIMARY, e -> updateStudent());
        JButton clearButton = createButton("Clear Form", Color.GRAY, e -> clearForm());
        JButton deleteButton = createButton("Delete Student", DANGER, e -> deleteStudent());
        
        // Add components to panel
        add(titleLabel);
        add(Box.createVerticalStrut(20));
        add(createFieldPanel("Student ID", idField));
        add(Box.createVerticalStrut(10));
        add(createFieldPanel("Full Name", nameField));
        add(Box.createVerticalStrut(10));
        add(createFieldPanel("Age", ageField));
        add(Box.createVerticalStrut(10));
        add(createFieldPanel("Course", courseField));
        add(Box.createVerticalStrut(25));
        add(addButton);
        add(Box.createVerticalStrut(10));
        add(updateButton);
        add(Box.createVerticalStrut(10));
        add(clearButton);
        add(Box.createVerticalStrut(10));
        add(deleteButton);
        add(Box.createVerticalGlue());
    }
    
    private JPanel createFieldPanel(String label, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(5, 2));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        panel.add(labelComp, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JTextField createFormField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true),
            new EmptyBorder(5, 10, 5, 10)
        ));
        field.putClientProperty("JTextField.placeholderText", placeholder);
        
        return field;
    }
    
    private JButton createButton(String text, Color color, ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        button.addActionListener(action);
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String course = courseField.getText().trim();
            
            if (name.isEmpty() || course.isEmpty()) {
                showError("Please fill in all fields");
                return;
            }
            
            Student student = new Student(id, name, age, course);
            if (controller.addStudent(student)) {
                tablePanel.refreshTable();
                clearForm();
                showMessage("Student added successfully!");
            } else {
                showError("A student with this ID already exists!");
            }
        } catch (NumberFormatException ex) {
            showError("Please enter valid numeric values for ID and Age!");
        }
    }
    
    private void updateStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String course = courseField.getText().trim();
            
            if (name.isEmpty() || course.isEmpty()) {
                showError("Please fill in all fields");
                return;
            }
            
            Student student = new Student(id, name, age, course);
            if (controller.updateStudent(student)) {
                tablePanel.refreshTable();
                showMessage("Student updated successfully!");
            } else {
                showError("Student not found!");
            }
        } catch (NumberFormatException ex) {
            showError("Please enter valid numeric values for ID and Age!");
        }
    }
    
    private void deleteStudent() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );
            
            if (confirm == JOptionPane.YES_OPTION) {
                if (controller.deleteStudent(id)) {
                    tablePanel.refreshTable();
                    clearForm();
                    showMessage("Student deleted successfully!");
                } else {
                    showError("Student not found!");
                }
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid student ID!");
        }
    }
    
    public void setStudentData(Student student) {
        if (student != null) {
            idField.setText(String.valueOf(student.getId()));
            nameField.setText(student.getName());
            ageField.setText(String.valueOf(student.getAge()));
            courseField.setText(student.getCourse());
        }
    }
    
    public void clearForm() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        courseField.setText("");
    }
    
    private void showMessage(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
