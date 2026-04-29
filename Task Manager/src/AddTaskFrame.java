
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddTaskFrame extends JFrame {
    private JTextField titleField, dueDateField;
    private JTextArea descriptionArea;
    private JButton saveButton;
    private User user;

    public AddTaskFrame(User user) {
        this.user = user;
        setTitle("Add Task");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5,10,5,10);

        JLabel titleLabel = new JLabel("Add New Task", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        add(titleLabel, gbc);

        gbc.gridwidth=1;
        gbc.gridx=0; gbc.gridy=1;
        add(new JLabel("Title:"), gbc);
        titleField = new JTextField();
        gbc.gridx=1; gbc.gridy=1;
        add(titleField, gbc);

        gbc.gridx=0; gbc.gridy=2;
        add(new JLabel("Description:"), gbc);
        descriptionArea = new JTextArea(5,20);
        JScrollPane scroll = new JScrollPane(descriptionArea);
        gbc.gridx=1; gbc.gridy=2;
        add(scroll, gbc);

        gbc.gridx=0; gbc.gridy=3;
        add(new JLabel("Due Date (YYYY-MM-DD):"), gbc);
        dueDateField = new JTextField();
        gbc.gridx=1; gbc.gridy=3;
        add(dueDateField, gbc);

        saveButton = new JButton("Save Task");
        gbc.gridx=0; gbc.gridy=4; gbc.gridwidth=2;
        add(saveButton, gbc);

        saveButton.addActionListener(e -> saveTask());
    }

    private void saveTask() {
        String title = titleField.getText();
        String description = descriptionArea.getText();
        String dueDate = dueDateField.getText();

        try(Connection conn = DatabaseConnection.getConnection()) {
            String query = "INSERT INTO tasks(user_id, title, description, due_date) VALUES (?,?,?,?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, user.id);
            stmt.setString(2, title);
            stmt.setString(3, description);
            stmt.setString(4, dueDate);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Task added successfully!");
            dispose();
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}

