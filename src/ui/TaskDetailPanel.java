package ui;

import model.Priority;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.function.Consumer;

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
    private JComboBox priorityBox;
    private JTextField dueDateField;
    private JLabel lastEditedLabel;
    private JButton editButton;
    private JButton saveButton;
    private JButton cancelButton;

    private Task currentTask;
    private DetailState  state = DetailState.VIEW;

    public TaskDetailPanel(Runnable goBack, Consumer<Task> saveTask) {
        setLayout(new BorderLayout());
        add(rootPanel, BorderLayout.CENTER);

        for (Priority priority : Priority.values()) {
            priorityBox.addItem(priority);
        }

        backButton.addActionListener(event -> goBack.run());
        editButton.addActionListener(event -> setState(DetailState.EDIT));
        cancelButton.addActionListener(event -> showTask(currentTask));
        saveButton.addActionListener(event -> saveChanges(saveTask));

        setState(DetailState.VIEW);

    }

    public void showTask(Task task){
        currentTask = task;
        titleField.setText(task.getTitle());
        titleField.setText(task.getTitle());
        descriptionArea.setText(task.getDescription());
        notesArea.setText(task.getNotes());
        priorityBox.setSelectedItem(currentTask.getPriority());

        LocalDate dueDate = task.getDueDate();
        dueDateField.setText(dueDate == null ? "" : dueDate.toString());
        lastEditedLabel.setText("Last edited at: " + task.getLastEdited());

        setState(DetailState.VIEW);

    }

    private void setState(DetailState state){
        this.state = state;
        boolean editing = this.state == DetailState.EDIT;

        titleField.setEditable(editing);
        descriptionArea.setEditable(editing);
        notesArea.setEditable(editing);
        dueDateField.setEditable(editing);
        priorityBox.setEditable(editing);

        editButton.setVisible(!editing);
        editButton.setVisible(!editing);
        saveButton.setVisible(editing);
        cancelButton.setVisible(!editing);

    }

    private void saveChanges(Consumer<Task> saveTask) {
        String title = titleField.getText().trim();
        if (title.isEmpty() || title.equals(" ")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid title");
            titleField.requestFocusInWindow();
            return;
        }

        String dateText = dueDateField.getText().trim();
        LocalDate dueDate;
        try {
            dueDate = dateText.isEmpty() ? null : LocalDate.parse(dateText);

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Please enter the date as YYYY-MM-DD");
            dueDateField.requestFocusInWindow();
            return;
        }

        Task updatedTask = new Task(
                currentTask.getId(),
                title,
                descriptionArea.getText(),
                notesArea.getText(),
                (Priority) priorityBox.getSelectedItem(),
                dueDate,
                Instant.now(),
                currentTask.isCompleted()
        );

        saveTask.accept(updatedTask);
        showTask(updatedTask);
        
    }



}
