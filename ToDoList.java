
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoList extends JFrame {

    DefaultListModel<String> taskList;
    JList<String> list;
    JTextField taskField;

    public ToDoList() {

        setTitle("My To-Do List");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("My To-Do List");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setHorizontalAlignment(JLabel.CENTER);

        taskField = new JTextField();
        taskField.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Task");
        JButton completeButton = new JButton("Complete Task");

        taskList = new DefaultListModel<>();
        list = new JList<>(taskList);
        list.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(list);

        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(completeButton);
        buttonPanel.add(deleteButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(inputPanel, BorderLayout.SOUTH);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String task = taskField.getText();

            if (!task.trim().isEmpty()) {
                taskList.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Please enter a task!");
            }
        });

        deleteButton.addActionListener(e -> {
            int index = list.getSelectedIndex();

            if (index != -1) {
                taskList.remove(index);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Please select a task!");
            }
        });

        completeButton.addActionListener(e -> {
            int index = list.getSelectedIndex();

            if (index != -1) {
                String task = taskList.get(index);
                list.setSelectedIndex(index);
                taskList.set(index, task + " (Completed)");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Please select a task!");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ToDoList();
    }
}
