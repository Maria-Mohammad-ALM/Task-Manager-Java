
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class EditTaskFrame extends JFrame {
    private JComboBox<String> taskCombo;
    private JTextField titleField, dueDateField;
    private JTextArea descriptionArea;
    private JButton saveButton;
    private User user;
    private int selectedTaskId;

    public EditTaskFrame(User user) {
        this.user = user;
        setTitle("Edit Task");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5,10,5,10);

        JLabel titleLabel = new JLabel("Edit Task", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        add(titleLabel, gbc);

        gbc.gridwidth=1;
        gbc.gridx=0; gbc.gridy=1;
        add(new JLabel("Select Task:"), gbc);

        taskCombo = new JComboBox<>();
        gbc.gridx=1; gbc.gridy=1;
        add(taskCombo, gbc);

        gbc.gridx=0; gbc.gridy=2;
        add(new JLabel("Title:"), gbc);
        titleField = new JTextField();
        gbc.gridx=1; gbc.gridy=2;
        add(titleField, gbc);

        gbc.gridx=0; gbc.gridy=3;
        add(new JLabel("Description:"), gbc);
        descriptionArea = new JTextArea(5,20);
        JScrollPane scroll = new JScrollPane(descriptionArea);
        gbc.gridx=1; gbc.gridy=3;
        add(scroll, gbc);

        gbc.gridx=0; gbc.gridy=4;
        add(new JLabel("Due Date (YYYY-MM-DD):"), gbc);
        dueDateField = new JTextField();
        gbc.gridx=1; gbc.gridy=4;
        add(dueDateField, gbc);

        saveButton = new JButton("Save Changes");
        gbc.gridx=0; gbc.gridy=5; gbc.gridwidth=2;
        add(saveButton, gbc);

        loadTasks();

        taskCombo.addActionListener(e -> loadTaskDetails());
        saveButton.addActionListener(e -> saveChanges());
    }

    private void loadTasks() {
        try(Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT task_id, title FROM tasks WHERE user_id=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, user.id);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                taskCombo.addItem(rs.getInt("task_id") + " - " + rs.getString("title"));
            }
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading tasks: " + ex.getMessage());
        }
    }

    private void loadTaskDetails() {
        if(taskCombo.getSelectedItem() == null) return;
        String selected = (String) taskCombo.getSelectedItem();
        selectedTaskId = Integer.parseInt(selected.split(" - ")[0]);

        try(Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM tasks WHERE task_id=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, selectedTaskId);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                titleField.setText(rs.getString("title"));
                descriptionArea.setText(rs.getString("description"));
                dueDateField.setText(rs.getString("due_date"));
            }
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading task details: " + ex.getMessage());
        }
    }

    private void saveChanges() {
        try(Connection conn = DatabaseConnection.getConnection()) {
            String query = "UPDATE tasks SET title=?, description=?, due_date=? WHERE task_id=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, titleField.getText());
            stmt.setString(2, descriptionArea.getText());
            stmt.setString(3, dueDateField.getText());
            stmt.setInt(4, selectedTaskId);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Task updated successfully!");
            dispose();
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error saving changes: " + ex.getMessage());
        }
    }
}
