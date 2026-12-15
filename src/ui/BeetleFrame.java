package ui;

import data.TaskFileIO;
import data.TaskStore;
import model.Priority;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public class BeetleFrame extends JFrame {
    private CardLayout cardLayout =  new CardLayout();
    private JPanel cards = new JPanel(cardLayout);

    //store that keeps the tasks inside
    private TaskStore store = new TaskStore(new TaskFileIO(
            Paths.get(System.getProperty("user.home"), ".beetle", "tasks.properties")
    ));


    /**
     * Beetle Frame Method that is the main application page
     * and presentation methods
     */
    public BeetleFrame() throws IOException {
        super("Beetle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        store.load();
        TaskTableModel tableModel = new TaskTableModel(store);

        // The task table model grabbing the store and cards
        //adding to the list

       TaskListPanel taskListPanel = new TaskListPanel(tableModel);
       cards.add(taskListPanel, "Tasks");

       TaskDetailPanel detailPanel = new TaskDetailPanel(this ::showTasks, updatedTask -> {
            try {
                store.save(updatedTask);
                tableModel.reload();
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
       });

       cards.add(detailPanel, "Task Details");

       //toolbar for each task that is being displayed
        JPanel toolbar = getToolbar(taskListPanel, detailPanel);
        taskListPanel.add(toolbar, BorderLayout.NORTH);

        add(cards, BorderLayout.CENTER);
        showTasks();

        setSize(600,300);
        setLocationRelativeTo(null);

    }

    /**
     * Extracted method for the open button for the tasks on the
     * main beetle task methods
     *
     * @param taskListPanel task list panel that displays each task
     * @param detailPanel details panels functionality for the task
     * @return the toolbar for the task
     */
    private JPanel getToolbar(TaskListPanel taskListPanel, TaskDetailPanel detailPanel) {
        JButton openButton = new JButton("Open Task");
        openButton.addActionListener(e -> {
            UUID selectedId = taskListPanel.getSelectedTaskId();
            if (selectedId == null) {
                JOptionPane.showMessageDialog(this, "Please select a task first");
                return;
            }

            store.findById(selectedId).ifPresent(savedTask -> {
                detailPanel.showTask(savedTask);
                cardLayout.show(cards, "Task Details");
            });

        });

        JButton newTaskButton = new JButton("New Task");
        newTaskButton.addActionListener(e -> {
            detailPanel.showNewTask();
            cardLayout.show(cards, "Task Details");
        });


        JPanel toolbar = new JPanel();
        toolbar.add(newTaskButton);
        toolbar.add(openButton);
        return toolbar;
    }

    /**
     * Method that shows the task in the cards layout and
     * labels them
     */
    private void showTasks(){
        cardLayout.show(cards,"Tasks");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->{
            try {
                new BeetleFrame().setVisible(true);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Could not load Beetle tasks.\n" + e.getMessage());
            }
        });
    }


}
