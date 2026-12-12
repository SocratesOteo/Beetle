package ui;

import model.Task;

import javax.swing.*;
import java.awt.*;

/**
 * Task View Class panel that handles the display and
 * method function needed in the page, connected to
 * the TaskDetailPanel Form
 *
 * @author socrates
 */
public class TaskDetailPanel extends JPanel {
    private JPanel rootPanel;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JTextArea notesArea;
    private JButton backButton;

    public TaskDetailPanel(Runnable goBack) {
        setLayout(new BorderLayout());
        add(rootPanel, BorderLayout.CENTER);

        titleField.setEditable(false);
        descriptionArea.setEditable(false);
        notesArea.setEditable(false);

        backButton.addActionListener(event -> goBack.run());

    }

    public void showTask(Task task){
        titleField.setText(task.getTitle());
        descriptionArea.setText(task.getDescription());
        notesArea.setText(task.getNotes());
    }


}
