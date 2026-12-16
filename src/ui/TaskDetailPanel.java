package ui;

import model.Priority;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.io.UncheckedIOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;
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

    /**
     * Constructor that presents the details of the task on the
     * Task detail page
     *
     * @param goBack Go back action listener
     * @param saveTask Save task button functionality
     */
    public TaskDetailPanel(Runnable goBack, Consumer<Task> saveTask) {
        setLayout(new BorderLayout());
        add(rootPanel, BorderLayout.CENTER);

        for (Priority priority : Priority.values()) {
            priorityBox.addItem(priority);
        }

        backButton.addActionListener(event -> goBack.run());
        editButton.addActionListener(event -> setState(DetailState.EDIT));
        cancelButton.addActionListener(event ->{
                if (state == DetailState.VIEW) {
                    goBack.run();
            } else {
                showTask(currentTask);
            }
        });
        saveButton.addActionListener(event -> saveChanges(saveTask));

        setState(DetailState.VIEW);
        JPanel actions =  new JPanel(new FlowLayout(FlowLayout.LEADING, 8, 4));
        actions.setBorder(BorderFactory.createEmptyBorder(4, 8, 6, 8));
        actions.add(backButton);
        actions.add(editButton);
        actions.add(saveButton);
        actions.add(cancelButton);

        add(actions, BorderLayout.PAGE_END);


    }

    /**
     * Method that shows the task in the Task details page
     *
     * @param task The task of whose details are being displayed.
     */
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

    /**
     * Method that sets the editing state, and as a result
     * prevents certain buttons from being pressed and
     * whether things can be edited.
     *
     * @param state the state which will decide page functionality
     */
    private void setState(DetailState state){
        this.state = state;
        boolean editing = this.state == DetailState.EDIT || this.state == DetailState.NEW;
        saveButton.setText(this.state == DetailState.NEW ? "Create Task" : "Save Changes");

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

    /**
     * Method that saves the changes in the EDIT state
     * and returns the new saved object state
     *
     * @param saveTask the task being saved
     */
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

        boolean creating = state == DetailState.NEW;
        UUID id = creating ? UUID.randomUUID() : currentTask.getId();
        boolean completed = !creating && currentTask.isCompleted();

        Task updatedTask = new Task(
                id,
                title,
                descriptionArea.getText(),
                notesArea.getText(),
                (Priority) priorityBox.getSelectedItem(),
                dueDate,
                Instant.now(),
                completed
        );

        try{
            saveTask.accept(updatedTask);
            showTask(updatedTask);
        } catch (UncheckedIOException e) {
            JOptionPane.showMessageDialog(this,
                    "Task could not be saved.\n" + e.getCause().getMessage());
        }

    }

    /**
     * Method that shows the page for a new task when
     * the new task button is clicked.
     *
     */
    public void showNewTask(){
        currentTask = null;

        titleField.setText("");
        descriptionArea.setText("");
        notesArea.setText("");
        dueDateField.setText("");
        priorityBox.setSelectedItem(Priority.MEDIUM);
        lastEditedLabel.setText("");

        setState(DetailState.NEW);

    }





}
