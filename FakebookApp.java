/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MiniProjectOOP;

/**
 *
 * @author Anyarat Namwong
 */
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class FakebookApp {

    private static final String FILE_NAME = "users.txt"; // User data storage file

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FakebookApp::createMainGUI);
    }

    private static void createMainGUI() {
        // JFrame
        JFrame frame = new JFrame("Fakebook App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Fakebook", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 40));
        frame.add(titleLabel, BorderLayout.NORTH);
        titleLabel.setLayout(new BoxLayout(titleLabel, BoxLayout.Y_AXIS));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 50, 0, 50)); 

        // Center panel (form for login)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(15);
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(15);
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        JLabel message = new JLabel("", JLabel.CENTER);

        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        centerPanel.add(userLabel, gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        centerPanel.add(userField, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 1;
        centerPanel.add(passLabel, gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        centerPanel.add(passField, gbc);

        // Message
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        message.setForeground(Color.RED);
        centerPanel.add(message, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        centerPanel.add(registerButton, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3;
        centerPanel.add(loginButton, gbc);

        frame.add(centerPanel, BorderLayout.CENTER);

        // Action for Login
        loginButton.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());
            
            if (checkLogin(FILE_NAME, username, password)) {
                frame.getContentPane().removeAll();
                JLabel successLabel = new JLabel("Successfully logged in!!", JLabel.CENTER);
                successLabel.setFont(new Font("Arial", Font.BOLD, 28));
                frame.add(successLabel, BorderLayout.CENTER);
                frame.revalidate();
                frame.repaint();
            } else {
                message.setText("Invalid Username or Password");
            }
        });

        // Action for Register
        registerButton.addActionListener(e -> new RegisterWindow(frame, FILE_NAME));

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static boolean checkLogin(String fileName, String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    if (parts[0].equals(username) && parts[1].equals(password)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            return false;
        }
        return false;
    }

    private static void showSuccess(JFrame parent) {
        JFrame successFrame = new JFrame("Fakebook App");
        successFrame.setSize(400, 200);
        JLabel label = new JLabel("Successfully logged in!!", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        successFrame.add(label);
        successFrame.setLocationRelativeTo(parent);
        successFrame.setVisible(true);
    }
}

/* ==================== Register Window ==================== */
class RegisterWindow extends JDialog {

    public RegisterWindow(JFrame parent, String fileName) {
        super(parent, "Register Account", true);
        setSize(450, 350);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("Register Account", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(titleLabel, gbc);

        // Username
        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(20);
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST;
        add(userLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.CENTER;
        add(userField, gbc);

        // Password
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(20);

        // Show Password
        JButton showPassBtn = new JButton("👁");
        showPassBtn.setMargin(new Insets(2, 2, 2, 2));
        showPassBtn.setFocusable(false);

        showPassBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                passField.setEchoChar((char)0); // แสดง password
            }
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                passField.setEchoChar('\u2022'); // ซ่อน password
            }
        });

        // Panel Password + Show Button
        JPanel passPanel = new JPanel(new BorderLayout());
        passPanel.add(passField, BorderLayout.CENTER);
        passPanel.add(showPassBtn, BorderLayout.EAST);
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST;
        add(passLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.anchor = GridBagConstraints.CENTER;
        add(passPanel, gbc);

        // Gmail 
        JLabel gmailLabel = new JLabel("Gmail:");
        JTextField gmailField = new JTextField(20);
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.WEST;
        add(gmailLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.anchor = GridBagConstraints.CENTER;
        add(gmailField, gbc);

        // Message
        JLabel message = new JLabel("", JLabel.CENTER);
        message.setForeground(Color.RED);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(message, gbc);

        // Register button
        JButton registerBtn = new JButton("Register");
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(registerBtn, gbc);

        // Action listener
        registerBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());
            String gmail = gmailField.getText().trim();
            
            // Check for duplicate username
            if (isUsernameTaken(fileName, username)) {
                message.setText("This username is already in use.");
                return;
            }
            
            String validationMessage = validateInput(password, gmail);
            if (validationMessage.isEmpty()) {
                saveUser(fileName, username, password, gmail);
                JOptionPane.showMessageDialog(this, "Register Successful!");
                dispose(); // Close register window
            } else {
                message.setText(validationMessage);
            }
        });

        setLocationRelativeTo(parent);
        setVisible(true);
    }
    
    // Function to check for duplicate username
    private boolean isUsernameTaken(String fileName, String username) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 1 && parts[0].equals(username)) {
                    return true; // username ซ้ำ
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // validateInput returns "" if valid, else error message
    private String validateInput(String pass, String gmail) {
        if (!pass.matches(".*[A-Z].*")) {
            return "Password must contain at least 1 uppercase letter.";
        }
        if (!pass.matches(".*[a-z].*")) {
            return "Password must contain at least 1 lowercase letter.";
        }
        if (!pass.matches(".*[0-9].*")) {
            return "Password must contain at least 1 number.";
        }
        if (!pass.matches(".*[!@#$%^&*_-].*")) {
            return "Password must contain at least 1 special character (!@#$%^&*_-).";
        }
        if (!gmail.endsWith("@gmail.com")) {
            return "Gmail must end with @gmail.com.";
        }
        return ""; // valid
    }

    private void saveUser(String fileName, String user, String pass, String gmail) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(user + "," + pass + "," + gmail);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
