import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private JFrame frame;
    private JTextField customerInfoField;

    public Customer() {
        
        frame = new JFrame("Customer");  
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(100, 150, 200)); 
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        JLabel titleLabel = new JLabel("CUSTOMER");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.YELLOW);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);  
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(titleLabel, gbc);


        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));  

        
        JButton customerDetailsButton = createButton("Customer Details");
        JButton searchCustomerButton = createButton("Search Customer");
        JButton addCustomerButton = createButton("Add Customer");
        JButton deleteCustomerButton = createButton("Delete Customer");

        
        buttonPanel.add(customerDetailsButton);
        buttonPanel.add(searchCustomerButton);
        buttonPanel.add(addCustomerButton);
        buttonPanel.add(deleteCustomerButton);

        
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 1;
        frame.add(buttonPanel, gbc);

        
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setBackground(Color.RED); 
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        frame.add(backButton, gbc);

        
        customerDetailsButton.addActionListener(e -> showCustomerDetails());
        searchCustomerButton.addActionListener(e -> searchCustomer());
        addCustomerButton.addActionListener(e -> addCustomer());
        deleteCustomerButton.addActionListener(e -> deleteCustomer()); 
        backButton.addActionListener(e -> {
            frame.dispose(); 
            new AdminDashboard(); 
        });

        
        customerInfoField = new JTextField();
        customerInfoField.setEditable(false);
        customerInfoField.setBackground(new Color(0, 0, 139)); 
        customerInfoField.setForeground(new Color(135, 206, 235)); 
        updateCustomerInfo(); 
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        frame.add(customerInfoField, gbc);

        
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

   
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setBackground(new Color(0, 128, 255)); 
        button.setForeground(Color.WHITE); 
        return button;
    }

    
    private void showCustomerDetails() {
        StringBuilder customerDetails = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("customers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                customerDetails.append(line).append("\n");
            }
        } catch (IOException e) {
            customerDetails.append("Error reading customer details.");
        }
        JOptionPane.showMessageDialog(frame, customerDetails.toString(), "Customer Details", JOptionPane.INFORMATION_MESSAGE);
    }

    
    private void searchCustomer() {
        String customerId = JOptionPane.showInputDialog(frame, "Enter Customer ID to Search:");
        if (customerId == null || customerId.trim().isEmpty()) return;

        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader("customers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains("Customer ID: " + customerId)) {  // Change to search by customer ID
                    JOptionPane.showMessageDialog(frame, line, "Customer Found", JOptionPane.INFORMATION_MESSAGE);
                    found = true;
                    break;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error reading customer details.");
        }
        if (!found) {
            JOptionPane.showMessageDialog(frame, "Customer not found.", "Search Result", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Delete a customer from the system by ID
    private void deleteCustomer() {
        String customerId = JOptionPane.showInputDialog(frame, "Enter Customer ID to Delete:");
        if (customerId == null || customerId.trim().isEmpty()) return;

        List<String> updatedCustomers = new ArrayList<>();
        boolean customerDeleted = false;

        try (BufferedReader br = new BufferedReader(new FileReader("customers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.contains("Customer ID: " + customerId)) {  // Change to delete by customer ID
                    updatedCustomers.add(line);
                } else {
                    customerDeleted = true;
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error reading customer details.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (customerDeleted) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("customers.txt"))) {
                for (String customer : updatedCustomers) {
                    writer.write(customer + "\n");
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(frame, "Error updating customer list.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(frame, "Customer deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Customer not found.", "Error", JOptionPane.WARNING_MESSAGE);
        }

        updateCustomerInfo(); 
    }

    // Add a new customer
    private void addCustomer() {
        JPanel panel = new JPanel(new GridLayout(7, 2));
        
        JTextField customerIdField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField roomNumberField = new JTextField();
        JTextField mobileField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField paymentField = new JTextField();
        JTextField acTypeField = new JTextField();
        
        panel.add(new JLabel("Customer ID:"));
        panel.add(customerIdField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Room Number:"));
        panel.add(roomNumberField);
        panel.add(new JLabel("Mobile:"));
        panel.add(mobileField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Payment:"));
        panel.add(paymentField);
        panel.add(new JLabel("AC/Non-AC:"));
        panel.add(acTypeField);

        int option = JOptionPane.showConfirmDialog(frame, panel, "Add Customer", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String customerId = customerIdField.getText();
            String name = nameField.getText();
            String roomNumber = roomNumberField.getText();
            String mobile = mobileField.getText();
            String email = emailField.getText();
            String payment = paymentField.getText();
            String acType = acTypeField.getText();

            if (customerId.isEmpty() || name.isEmpty() || roomNumber.isEmpty() || mobile.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("customers.txt", true))) {
                writer.write("Customer ID: " + customerId + ", Name: " + name + ", Room Number: " + roomNumber + ", Mobile: " + mobile + ", Email: " + email + ", Payment: " + payment + ", AC Type: " + acType + "\n");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(frame, "Error saving customer details.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            JOptionPane.showMessageDialog(frame, "Customer added successfully!");

            // Update the customer info after adding a new customer
            updateCustomerInfo();
        }
    }

    
    private void updateCustomerInfo() {
        int totalCustomers = 0;
        double totalMoney = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("customers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                totalCustomers++;
                String[] details = line.split(",");
                for (String detail : details) {
                    if (detail.trim().startsWith("Payment:")) {
                        String paymentStr = detail.split(":")[1].trim();
                        totalMoney += Double.parseDouble(paymentStr);
                    }
                }
            }
        } catch (IOException e) {
            customerInfoField.setText("Error loading customer info.");
            return;
        }

        customerInfoField.setText("Total Customers: " + totalCustomers + " | Total Money: BDT " + totalMoney);
    }

    public static void main(String[] args) {
        new Customer();
    }
}

