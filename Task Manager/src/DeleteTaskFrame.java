
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteTaskFrame extends JFrame {
    private JComboBox<String> taskCombo;
    private JButton deleteButton;
    private User user;
    private int selectedTaskId;

    public DeleteTaskFrame(User user) {
        this.user = user;
        setTitle("Delete Task");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5,10,5,10);

        JLabel titleLabel = new JLabel("Delete Task", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        add(titleLabel, gbc);

        gbc.gridwidth=1;
        gbc.gridx=0; gbc.gridy=1;
        add(new JLabel("Select Task:"), gbc);

        taskCombo = new JComboBox<>();
        gbc.gridx=1; gbc.gridy=1;
        add(taskCombo, gbc);

        deleteButton = new JButton("Delete Task");
        gbc.gridx=0; gbc.gridy=2; gbc.gridwidth=2;
        add(deleteButton, gbc);

        loadTasks();

        taskCombo.addActionListener(e -> {
            if(taskCombo.getSelectedItem()!=null)
                selectedTaskId = Integer.parseInt(((String)taskCombo.getSelectedItem()).split(" - ")[0]);
        });

        deleteButton.addActionListener(e -> deleteTask());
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

    private void deleteTask() {
        if(JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this task?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            try(Connection conn = DatabaseConnection.getConnection()) {
                String query = "DELETE FROM tasks WHERE task_id=?";
                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setInt(1, selectedTaskId);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Task deleted successfully!");
                dispose();
            } catch(SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting task: " + ex.getMessage());
            }
        }
    }
}

