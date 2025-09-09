package com.studentmanagement.view;

import com.studentmanagement.controller.StudentController;
import com.studentmanagement.model.Student;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * Panel containing the student data table and search functionality.
 */
public class StudentTablePanel extends JPanel {
    private final StudentController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    public StudentTablePanel(StudentController controller) {
        this.controller = controller;
        initializeUI();
        refreshTable();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Search panel
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            new EmptyBorder(10, 10, 10, 10)
        ));
        searchPanel.setBackground(Color.WHITE);
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true),
            new EmptyBorder(5, 10, 5, 10)
        ));
        searchField.setPreferredSize(new Dimension(200, 30));
        
        JButton searchButton = new JButton("Search");
        styleButton(searchButton, new Color(70, 130, 180));
        searchButton.addActionListener(e -> searchStudents());
        
        JPanel searchInputPanel = new JPanel(new BorderLayout(10, 0));
        searchInputPanel.add(searchField, BorderLayout.CENTER);
        searchInputPanel.add(searchButton, BorderLayout.EAST);
        
        searchPanel.add(searchLabel, BorderLayout.WEST);
        searchPanel.add(searchInputPanel, BorderLayout.CENTER);
        
        // Table setup
        String[] columns = {"ID", "Name", "Age", "Course"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table cells non-editable
            }
        };
        
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        table.setGridColor(new Color(240, 240, 240));
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(new Color(220, 240, 255));
        table.setSelectionForeground(Color.BLACK);
        
        // Table header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(248, 249, 250));
        header.setForeground(new Color(73, 80, 87));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(222, 226, 230)));
        header.setReorderingAllowed(false);
        
        // Add mouse listener for row selection
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    int id = (int) tableModel.getValueAt(selectedRow, 0);
                    Student student = controller.getStudentById(id);
                    if (student != null) {
                        // Notify parent component to update form
                        Container parent = getParent();
                        while (parent != null && !(parent instanceof MainWindow)) {
                            parent = parent.getParent();
                        }
                        if (parent != null) {
                            MainWindow mainWindow = (MainWindow) parent;
                            mainWindow.getFormPanel().setStudentData(student);
                        }
                    }
                }
            }
        });
        
        // Add components to panel
        add(searchPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
    
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(100, 30));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
    }
    
    public void refreshTable() {
        // Clear existing data
        tableModel.setRowCount(0);
        
        // Get all students and add to table
        List<Student> students = controller.getAllStudents();
        for (Student student : students) {
            Object[] row = {
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getCourse()
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchStudents() {
        String query = searchField.getText().trim();
        List<Student> searchResults = controller.searchStudents(query);
        
        // Clear existing data
        tableModel.setRowCount(0);
        
        // Add search results to table
        for (Student student : searchResults) {
            Object[] row = {
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getCourse()
            };
            tableModel.addRow(row);
        }
    }
}
