
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewTasksFrame extends JFrame {
    private JTable taskTable;
    private User user;

    public ViewTasksFrame(User user) {
        this.user = user;
        setTitle("View Tasks");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Your Tasks", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);

        taskTable = new JTable();
        add(new JScrollPane(taskTable), BorderLayout.CENTER);

        loadTasks();
    }

    private void loadTasks() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Task ID");
        model.addColumn("Title");
        model.addColumn("Description");
        model.addColumn("Status");
        model.addColumn("Due Date");

        try(Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM tasks WHERE user_id=?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, user.id);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("task_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("status"),
                        rs.getString("due_date")
                });
            }
            taskTable.setModel(model);
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading tasks: " + ex.getMessage());
        }
    }
}


