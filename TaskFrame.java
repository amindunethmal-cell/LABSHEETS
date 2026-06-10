import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class TaskFrame extends JFrame {
    private JTextField txtTaskId;
    private JTextField txtTaskTitle;
    private JComboBox<String> cmbStatus;
    private JButton btnAdd, btnSearch, btnUpdate, btnDelete, btnClear;
    private TaskDAO taskDAO;

    public TaskFrame() {
        taskDAO = new TaskDAO();
        setTitle("Task Tracker System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Task ID:"));
        txtTaskId = new JTextField();
        add(txtTaskId);

        add(new JLabel("Task Title:"));
        txtTaskTitle = new JTextField();
        add(txtTaskTitle);

        add(new JLabel("Status:"));
        String[] statuses = {"Pending", "In Progress", "Completed"};
        cmbStatus = new JComboBox<>(statuses);
        add(cmbStatus);

        btnAdd = new JButton("Add");
        btnSearch = new JButton("Search");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        add(btnAdd);
        add(btnSearch);
        add(btnUpdate);
        add(btnDelete);
        add(btnClear);

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer id = validateAndGetId();
                if (id == null) return;

                String title = txtTaskTitle.getText().trim();
                String status = (String) cmbStatus.getSelectedItem();

                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(TaskFrame.this, "Task title cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    Task task = new Task(id, title, status);
                    boolean success = taskDAO.addTask(task);
                    if (success) {
                        JOptionPane.showMessageDialog(TaskFrame.this, "Task added successfully.");
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog(TaskFrame.this, "Task ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(TaskFrame.this, "Database Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer id = validateAndGetId();
                if (id == null) return;

                try {
                    Task task = taskDAO.getTaskById(id);
                    if (task != null) {
                        txtTaskTitle.setText(task.getTaskTitle());
                        cmbStatus.setSelectedItem(task.getStatus());
                    } else {
                        JOptionPane.showMessageDialog(TaskFrame.this, "Task not found.", "Information", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(TaskFrame.this, "Database Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer id = validateAndGetId();
                if (id == null) return;

                String title = txtTaskTitle.getText().trim();
                String status = (String) cmbStatus.getSelectedItem();

                if (title.isEmpty()) {
                    JOptionPane.showMessageDialog(TaskFrame.this, "Task title cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    Task task = new Task(id, title, status);
                    boolean success = taskDAO.updateTask(task);
                    if (success) {
                        JOptionPane.showMessageDialog(TaskFrame.this, "Task updated successfully.");
                    } else {
                        JOptionPane.showMessageDialog(TaskFrame.this, "Task ID not found to update.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(TaskFrame.this, "Database Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer id = validateAndGetId();
                if (id == null) return;

                try {
                    boolean success = taskDAO.deleteTask(id);
                    if (success) {
                        JOptionPane.showMessageDialog(TaskFrame.this, "Task deleted successfully.");
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog(TaskFrame.this, "Task ID not found to delete.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(TaskFrame.this, "Database Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private Integer validateAndGetId() {
        try {
            return Integer.parseInt(txtTaskId.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Task ID must be a valid integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void clearFields() {
        txtTaskId.setText("");
        txtTaskTitle.setText("");
        cmbStatus.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TaskFrame().setVisible(true);
            }
        });
    }
}