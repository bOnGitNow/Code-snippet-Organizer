import javax.swing.*;
import java.awt.*;

public class TaskUI extends JFrame {

    DefaultListModel<String> model = new DefaultListModel<>();
    JList<String> taskList = new JList<>(model);

    public TaskUI() {
        setTitle("Task Manager");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new JScrollPane(taskList), BorderLayout.CENTER);

        // Buttons panel
        JPanel panel = new JPanel();

        JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");
        JButton toggleBtn = new JButton("Toggle Done");
        JButton refreshBtn = new JButton("Refresh");

        panel.add(addBtn);
        panel.add(deleteBtn);
        panel.add(toggleBtn);
        panel.add(refreshBtn);

        add(panel, BorderLayout.SOUTH);

        // Actions
        addBtn.addActionListener(e -> addTask());
        deleteBtn.addActionListener(e -> deleteTask());
        toggleBtn.addActionListener(e -> toggleTask());
        refreshBtn.addActionListener(e -> refreshList());

        refreshList();
        setVisible(true);
    }

    void refreshList() {
        model.clear();
        for (Main.Task t : Main.tasks) {
            model.addElement(t.toString());
        }
    }

    void addTask() {
        String desc = JOptionPane.showInputDialog("Enter task:");
        if (desc != null && !desc.isEmpty()) {
            Main.tasks.add(new Main.Task(Main.nextId++, desc, false, null, Main.Priority.MEDIUM));
            Main.saveToDB();
            refreshList();
        }
    }

    void deleteTask() {
        int index = taskList.getSelectedIndex();
        if (index != -1) {
            Main.tasks.remove(index);
            Main.saveToDB();
            refreshList();
        }
    }

    void toggleTask() {
        int index = taskList.getSelectedIndex();
        if (index != -1) {
            Main.Task t = Main.tasks.get(index);
            t.isDone = !t.isDone;
            Main.saveToDB();
            refreshList();
        }
    }
}