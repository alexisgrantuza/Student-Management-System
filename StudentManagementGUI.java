import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class StudentManagementGUI extends JFrame {
    private ArrayList<Student> students = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField idField, nameField, ageField, courseField, searchField;
    
    private static final Color PRIMARY = new Color(64, 158, 255);
    private static final Color PRIMARY_HOVER = new Color(58, 142, 230);
    private static final Color SUCCESS = new Color(82, 196, 26);
    private static final Color SUCCESS_HOVER = new Color(73, 176, 23);
    private static final Color DANGER = new Color(255, 77, 79);
    private static final Color DANGER_HOVER = new Color(230, 69, 71);
    private static final Color BACKGROUND = new Color(250, 250, 250);
    private static final Color CARD_BACKGROUND = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(51, 51, 51);
    private static final Color TEXT_SECONDARY = new Color(115, 115, 115);
    private static final Color BORDER = new Color(230, 230, 230);

    public StudentManagementGUI() {
        initializeFrame();
        setupComponents();
        setVisible(true);
    }

    private void initializeFrame() {
        setTitle("Student Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND);
        
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupComponents() {
        // Header
        add(createHeader(), BorderLayout.NORTH);
        
        // Main content area
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Left side - Form
        mainPanel.add(createFormPanel(), BorderLayout.WEST);
        
        // Right side - Table and search
        JPanel rightPanel = new JPanel(new BorderLayout(0, 15));
        rightPanel.setBackground(BACKGROUND);
        rightPanel.add(createSearchPanel(), BorderLayout.NORTH);
        rightPanel.add(createTablePanel(), BorderLayout.CENTER);
        
        mainPanel.add(rightPanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY);
        headerPanel.setPreferredSize(new Dimension(0, 80));
        headerPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel titleLabel = new JLabel("Student Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Manage student records efficiently");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));

        JPanel titleContainer = new JPanel(new BorderLayout());
        titleContainer.setBackground(PRIMARY);
        titleContainer.add(titleLabel, BorderLayout.NORTH);
        titleContainer.add(subtitleLabel, BorderLayout.CENTER);

        headerPanel.add(titleContainer, BorderLayout.WEST);
        return headerPanel;
    }

    private JPanel createFormPanel() {
        JPanel formCard = new JPanel();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setBackground(CARD_BACKGROUND);
        formCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            new EmptyBorder(25, 25, 25, 25)
        ));
        formCard.setPreferredSize(new Dimension(300, 0));

        // Form title
        JLabel formTitle = new JLabel("Student Information");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formTitle.setForeground(TEXT_PRIMARY);
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        formCard.add(formTitle);
        formCard.add(Box.createVerticalStrut(20));

        // Form fields
        idField = createFormField("Student ID");
        nameField = createFormField("Full Name");
        ageField = createFormField("Age");
        courseField = createFormField("Course");

        formCard.add(createFieldGroup("Student ID", idField));
        formCard.add(Box.createVerticalStrut(15));
        formCard.add(createFieldGroup("Full Name", nameField));
        formCard.add(Box.createVerticalStrut(15));
        formCard.add(createFieldGroup("Age", ageField));
        formCard.add(Box.createVerticalStrut(15));
        formCard.add(createFieldGroup("Course", courseField));
        formCard.add(Box.createVerticalStrut(25));

        // Buttons
        JPanel buttonPanel = createButtonPanel();
        formCard.add(buttonPanel);

        return formCard;
    }

    private JPanel createFieldGroup(String labelText, JTextField field) {
        JPanel group = new JPanel(new BorderLayout(0, 5));
        group.setBackground(CARD_BACKGROUND);
        group.setAlignmentX(Component.LEFT_ALIGNMENT);
        group.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.HANGING_BASELINE, 12));
        label.setForeground(TEXT_SECONDARY);

        group.add(label, BorderLayout.NORTH);
        group.add(field, BorderLayout.CENTER);

        return group;
    }

    private JTextField createFormField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(0, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            new EmptyBorder(8, 12, 8, 12)
        ));
        
        // Focus border
        field.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY, 2),
                    new EmptyBorder(7, 11, 7, 11)
                ));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER),
                    new EmptyBorder(8, 12, 8, 12)
                ));
            }
        });

        return field;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        buttonPanel.setBackground(CARD_BACKGROUND);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        JButton addButton = createStyledButton("Add Student", SUCCESS, SUCCESS_HOVER);
        JButton updateButton = createStyledButton("Update Student", PRIMARY, PRIMARY_HOVER);
        JButton deleteButton = createStyledButton("Delete Student", DANGER, DANGER_HOVER);

        // Button actions
        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        return buttonPanel;
    }

    private JButton createStyledButton(String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(hoverColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(hoverColor);
                } else {
                    g2.setColor(bgColor);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };

        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(0, 40));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JPanel createSearchPanel() {
        JPanel searchCard = new JPanel(new BorderLayout(15, 0));
        searchCard.setBackground(CARD_BACKGROUND);
        searchCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            new EmptyBorder(20, 25, 20, 25)
        ));

        JLabel searchLabel = new JLabel("Search Student");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        searchLabel.setForeground(TEXT_PRIMARY);

        searchField = createFormField("Enter Student ID");
        searchField.setPreferredSize(new Dimension(200, 35));

        JButton searchButton = createStyledButton("Search", PRIMARY, PRIMARY_HOVER);
        searchButton.setPreferredSize(new Dimension(100, 35));
        searchButton.addActionListener(e -> searchStudent());

        JPanel searchInputPanel = new JPanel(new BorderLayout(10, 0));
        searchInputPanel.setBackground(CARD_BACKGROUND);
        searchInputPanel.add(searchField, BorderLayout.CENTER);
        searchInputPanel.add(searchButton, BorderLayout.EAST);

        searchCard.add(searchLabel, BorderLayout.WEST);
        searchCard.add(searchInputPanel, BorderLayout.CENTER);

        return searchCard;
    }

    private JPanel createTablePanel() {
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(CARD_BACKGROUND);
        tableCard.setBorder(BorderFactory.createLineBorder(BORDER));

        // Table setup
        String[] columns = {"ID", "Name", "Age", "Course"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(240, 240, 240));
        table.setSelectionBackground(new Color(64, 158, 255, 30));
        table.setSelectionForeground(TEXT_PRIMARY);

        // Table header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(248, 249, 250));
        header.setForeground(TEXT_PRIMARY);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
        header.setPreferredSize(new Dimension(0, 40));

        // Table mouse listener
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    Student student = students.get(selectedRow);
                    idField.setText(String.valueOf(student.getId()));
                    nameField.setText(student.getName());
                    ageField.setText(String.valueOf(student.getAge()));
                    courseField.setText(student.getCourse());
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(Color.WHITE);

        tableCard.add(scrollPane, BorderLayout.CENTER);
        return tableCard;
    }

    private void addStudent() {
        try {
            if (validateInput()) {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String course = courseField.getText().trim();

                // Check for duplicate ID
                for (Student s : students) {
                    if (s.getId() == id) {
                        showErrorMessage("Student ID already exists!");
                        return;
                    }
                }

                Student student = new Student(id, name, age, course);
                students.add(student);
                tableModel.addRow(new Object[]{id, name, age, course});

                clearFields();
                showSuccessMessage("Student added successfully!");
            }
        } catch (NumberFormatException ex) {
            showErrorMessage("Please enter valid numeric values for ID and Age!");
        }
    }

    private void updateStudent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            try {
                if (validateInput()) {
                    int id = Integer.parseInt(idField.getText().trim());
                    String name = nameField.getText().trim();
                    int age = Integer.parseInt(ageField.getText().trim());
                    String course = courseField.getText().trim();

                    Student student = new Student(id, name, age, course);
                    students.set(selectedRow, student);
                    
                    tableModel.setValueAt(id, selectedRow, 0);
                    tableModel.setValueAt(name, selectedRow, 1);
                    tableModel.setValueAt(age, selectedRow, 2);
                    tableModel.setValueAt(course, selectedRow, 3);

                    clearFields();
                    showSuccessMessage("Student updated successfully!");
                }
            } catch (NumberFormatException ex) {
                showErrorMessage("Please enter valid numeric values for ID and Age!");
            }
        } else {
            showWarningMessage("Please select a student to update.");
        }
    }

    private void deleteStudent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                students.remove(selectedRow);
                tableModel.removeRow(selectedRow);
                clearFields();
                showSuccessMessage("Student deleted successfully!");
            }
        } else {
            showWarningMessage("Please select a student to delete.");
        }
    }

    private void searchStudent() {
        try {
            String searchText = searchField.getText().trim();
            if (searchText.isEmpty()) {
                showWarningMessage("Please enter a Student ID to search.");
                return;
            }

            int searchId = Integer.parseInt(searchText);
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getId() == searchId) {
                    table.setRowSelectionInterval(i, i);
                    table.scrollRectToVisible(table.getCellRect(i, 0, true));
                    
                    Student student = students.get(i);
                    idField.setText(String.valueOf(student.getId()));
                    nameField.setText(student.getName());
                    ageField.setText(String.valueOf(student.getAge()));
                    courseField.setText(student.getCourse());
                    
                    showSuccessMessage("Student found: " + student.getName());
                    return;
                }
            }
            showWarningMessage("Student with ID " + searchId + " not found!");
        } catch (NumberFormatException ex) {
            showErrorMessage("Please enter a valid Student ID!");
        }
    }

    private boolean validateInput() {
        if (idField.getText().trim().isEmpty() ||
            nameField.getText().trim().isEmpty() ||
            ageField.getText().trim().isEmpty() ||
            courseField.getText().trim().isEmpty()) {
            
            showErrorMessage("Please fill in all fields!");
            return false;
        }
        return true;
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        courseField.setText("");
        searchField.setText("");
        table.clearSelection();
    }

    private void showSuccessMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showWarningMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Warning", JOptionPane.WARNING_MESSAGE);
    }
}