
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterFrame extends JFrame {
    private JTextField usernameField, emailField;
    private JPasswordField passwordField;
    private JButton registerButton;

    public RegisterFrame() {
        setTitle("Task Manager - Register");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5,10,5,10);

        JLabel titleLabel = new JLabel("Create New Account", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        add(titleLabel, gbc);

        gbc.gridwidth=1;
        gbc.gridx=0; gbc.gridy=1;
        add(new JLabel("Username:"), gbc);
        usernameField = new JTextField();
        gbc.gridx=1; gbc.gridy=1;
        add(usernameField, gbc);

        gbc.gridx=0; gbc.gridy=2;
        add(new JLabel("Email:"), gbc);
        emailField = new JTextField();
        gbc.gridx=1; gbc.gridy=2;
        add(emailField, gbc);

        gbc.gridx=0; gbc.gridy=3;
        add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField();
        gbc.gridx=1; gbc.gridy=3;
        add(passwordField, gbc);

        registerButton = new JButton("Register");
        gbc.gridx=0; gbc.gridy=4; gbc.gridwidth=2;
        add(registerButton, gbc);

        registerButton.addActionListener(e -> register());
    }

    private void register() {
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        try(Connection conn = DatabaseConnection.getConnection()) {
            String query = "INSERT INTO users(username, email, password) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, email);
            stmt.setString(3, password);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "User registered successfully!");
            new LoginFrame().setVisible(true);
            dispose();
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
