
import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {
    private JButton addButton, editButton, deleteButton, viewButton;
    private User user;

    public MainMenuFrame(User user) {
        this.user = user;
        setTitle("Task Manager - Main Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10,20,10,20);

        JLabel titleLabel = new JLabel("Welcome, " + user.username, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        add(titleLabel, gbc);

        addButton = new JButton("Add Task");
        editButton = new JButton("Edit Task");
        deleteButton = new JButton("Delete Task");
        viewButton = new JButton("View Tasks");

        gbc.gridwidth=1; gbc.gridx=0; gbc.gridy=1;
        add(addButton, gbc);
        gbc.gridx=1;
        add(editButton, gbc);
        gbc.gridx=0; gbc.gridy=2;
        add(deleteButton, gbc);
        gbc.gridx=1;
        add(viewButton, gbc);

        addButton.addActionListener(e -> new AddTaskFrame(user).setVisible(true));
        editButton.addActionListener(e -> new EditTaskFrame(user).setVisible(true));
        deleteButton.addActionListener(e -> new DeleteTaskFrame(user).setVisible(true));
        viewButton.addActionListener(e -> new ViewTasksFrame(user).setVisible(true));
    }
}
