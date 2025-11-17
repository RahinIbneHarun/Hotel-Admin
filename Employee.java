import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Employee {
    private JFrame frame;
    private JTextField nameField, idField, positionField, contactField, salaryField, ageField;
    private JLabel employeeCountField, totalSalaryField;

    public Employee() {
        frame = new JFrame("Employee Management");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(150, 180, 250)); 
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title for the page
        JLabel titleLabel = new JLabel("EMPLOYEE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.YELLOW);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);  // Center title
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(titleLabel, gbc);

        // Panel to arrange buttons in a 2x2 grid
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));  // 2 rows, 2 columns, 10px gap

        // Buttons
        JButton employeeDetailsButton = createButton("Employee Details");
        JButton searchEmployeeButton = createButton("Search Employee");
        JButton addEmployeeButton = createButton("Add Employee");
        JButton deleteEmployeeButton = createButton("Delete Employee");

        // Add buttons to the panel
        buttonPanel.add(employeeDetailsButton);
        buttonPanel.add(searchEmployeeButton);
        buttonPanel.add(addEmployeeButton);
        buttonPanel.add(deleteEmployeeButton);

        // Set GridBagLayout for button panel
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 1;
        frame.add(buttonPanel, gbc);

        // Display employee count
        employeeCountField = new JLabel("Total Employees: " + getEmployeeCount());
        employeeCountField.setOpaque(true);
        employeeCountField.setBackground(new Color(0, 0, 139)); 
        employeeCountField.setForeground(new Color(135, 206, 250)); 
        gbc.gridx = 1;
        gbc.gridy = 2; // Move this one down to the next row
        frame.add(employeeCountField, gbc);

        // Total Salary Field
        totalSalaryField = new JLabel("Total Salary: " + getTotalSalary());
        totalSalaryField.setOpaque(true);
        totalSalaryField.setBackground(new Color(0, 0, 139)); 
        totalSalaryField.setForeground(new Color(135, 206, 250)); 
        gbc.gridx = 1;
        gbc.gridy = 3; // Next row
        frame.add(totalSalaryField, gbc);

        // Back Button
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(Color.RED); // Red background for the Back button
        gbc.gridx = 0;
        gbc.gridy = 4; // Set the position of the back button below the employee count
        gbc.gridwidth = 2;
        frame.add(backButton, gbc);

        // Add action listeners for the buttons
        employeeDetailsButton.addActionListener(e -> showEmployeeDetails());
        searchEmployeeButton.addActionListener(e -> searchEmployee());
        addEmployeeButton.addActionListener(e -> addEmployee()); // Action for adding employee
        deleteEmployeeButton.addActionListener(e -> deleteEmployee()); // Action for deleting employee
        backButton.addActionListener(e -> {
            frame.setVisible(false);
            new AdminDashboard();
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        return button;
    }

    private void showEmployeeDetails() {
        StringBuilder employeeDetails = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                employeeDetails.append(line).append("\n");
            }
        } catch (IOException e) {
            employeeDetails.append("Error reading employee details.");
        }
        JOptionPane.showMessageDialog(frame, employeeDetails.toString(), "Employee Details", JOptionPane.INFORMATION_MESSAGE);
    }

    // Search for a specific employee by ID
    private void searchEmployee() {
        String employeeId = JOptionPane.showInputDialog(frame, "Enter Employee ID to Search:");
        if (employeeId == null || employeeId.trim().isEmpty()) return;

        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains("Employee ID: " + employeeId)) {  // Search by Employee ID
                    JOptionPane.showMessageDialog(frame, line, "Employee Found", JOptionPane.INFORMATION_MESSAGE);
                    found = true;
                    break;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error reading employee details.");
        }
        if (!found) {
            JOptionPane.showMessageDialog(frame, "Employee not found.", "Search Result", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Delete a specific employee by ID
    private void deleteEmployee() {
        String employeeId = JOptionPane.showInputDialog(frame, "Enter Employee ID to Delete:");
        if (employeeId == null || employeeId.trim().isEmpty()) return;

        List<String> updatedEmployees = new ArrayList<>();
        boolean employeeDeleted = false;

        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.contains("Employee ID: " + employeeId)) {  // Delete by Employee ID
                    updatedEmployees.add(line);
                } else {
                    employeeDeleted = true;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error reading employee details.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (employeeDeleted) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt"))) {
                for (String employee : updatedEmployees) {
                    writer.write(employee + "\n");
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(frame, "Error updating employee list.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(frame, "Employee deleted successfully!");
            employeeCountField.setText("Total Employees: " + getEmployeeCount());
            totalSalaryField.setText("Total Salary: " + getTotalSalary());
        } else {
            JOptionPane.showMessageDialog(frame, "Employee not found.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void addEmployee() {
        JPanel panel = new JPanel(new GridLayout(6, 2));
        nameField = new JTextField();
        idField = new JTextField();
        positionField = new JTextField();
        contactField = new JTextField();
        salaryField = new JTextField();
        ageField = new JTextField();

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Employee ID:"));
        panel.add(idField);
        panel.add(new JLabel("Position:"));
        panel.add(positionField);
        panel.add(new JLabel("Contact:"));
        panel.add(contactField);
        panel.add(new JLabel("Salary:"));
        panel.add(salaryField);
        panel.add(new JLabel("Age:"));
        panel.add(ageField);

        int option = JOptionPane.showConfirmDialog(frame, panel, "Add Employee", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt", true))) {
                writer.write("Name: " + nameField.getText() + ", Employee ID: " + idField.getText() + ", Position: " + positionField.getText() + ", Contact: " + contactField.getText() + ", Salary: " + salaryField.getText() + ", Age: " + ageField.getText() + "\n");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(frame, "Error saving employee details.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            JOptionPane.showMessageDialog(frame, "Employee added successfully!");
            employeeCountField.setText("Total Employees: " + getEmployeeCount());
            totalSalaryField.setText("Total Salary: " + getTotalSalary());
        }
    }

    private int getEmployeeCount() {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            while (br.readLine() != null) {
                count++;
            }
        } catch (IOException e) {
            return 0;
        }
        return count;
    }

    // Calculate total salary of all employees
    private double getTotalSalary() {
        double totalSalary = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                for (String part : parts) {
                    if (part.trim().startsWith("Salary:")) {
                        String salaryStr = part.split(":")[1].trim();
                        totalSalary += Double.parseDouble(salaryStr);
                    }
                }
            }
        } catch (IOException e) {
            return 0;
        }
        return totalSalary;
    }

    public static void main(String[] args) {
        new Employee();
    }
}
