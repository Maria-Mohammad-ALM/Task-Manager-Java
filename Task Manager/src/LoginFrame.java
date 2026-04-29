
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginFrame extends JFrame {
    private JTextField inputField;
    private JPasswordField passwordField;
    private JRadioButton usernameOption, emailOption;
    private JButton loginButton, registerButton;

    public LoginFrame() {
        setTitle("Task Manager - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // منتصف الشاشة

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 10, 5, 10);

        JLabel titleLabel = new JLabel("Task Manager", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titleLabel, gbc);

        usernameOption = new JRadioButton("Username");
        emailOption = new JRadioButton("Email");
        ButtonGroup group = new ButtonGroup();
        group.add(usernameOption);
        group.add(emailOption);
        usernameOption.setSelected(true);

        JPanel radioPanel = new JPanel();
        radioPanel.add(usernameOption);
        radioPanel.add(emailOption);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        add(radioPanel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Username/Email:"), gbc);
        inputField = new JTextField();
        gbc.gridx = 1; gbc.gridy = 2;
        add(inputField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        add(new JLabel("Password:"), gbc);
        passwordField = new JPasswordField();
        gbc.gridx = 1; gbc.gridy = 3;
        add(passwordField, gbc);

        loginButton = new JButton("Login");
        registerButton = new JButton("Register");
        gbc.gridx = 0; gbc.gridy = 4;
        add(loginButton, gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        add(registerButton, gbc);

        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
            dispose();
        });
    }

    private void login() {
        String input = inputField.getText();
        String password = new String(passwordField.getPassword());
        String column = usernameOption.isSelected() ? "username" : "email";

        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM users WHERE " + column + "=? AND password=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, input);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("user_id");
                String username = rs.getString("username");
                User user = new User(userId, username, rs.getString("email"), password);
                new MainMenuFrame(user).setVisible(true);

                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new LoginFrame().setVisible(true);
    }
}
