package ui;

import data.TaskStore;
import model.Priority;
import model.Task;

import javax.swing.*;
import java.awt.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public class BeetleFrame extends JFrame {
    private CardLayout cardLayout =  new CardLayout();
    private JPanel cards = new JPanel(cardLayout);

    //store that keeps the tasks inside
    private TaskStore store = new TaskStore();


    /**
     * Beetle Frame Method that is the main application page
     * and presentation methods
     */
    public BeetleFrame() {
        super("Beetle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Temporary task used for testing
        Task tempTask =  new Task(UUID.randomUUID(),"Finish Beetle App",
                "Finish And Work on the Beetle App",
                "",
                Priority.HIGH,
                LocalDate.now().plusDays(2),
                Instant.now(),
                false
                );



        store.save(tempTask);
        TaskTableModel tableModel = new TaskTableModel(store);

        // The task table model grabbing the store and cards
        //adding to the list

       TaskListPanel taskListPanel = new TaskListPanel(tableModel);
       cards.add(taskListPanel, "Tasks");

       TaskDetailPanel detailPanel = new TaskDetailPanel(this ::showTasks, updatedTask -> {
           store.save(updatedTask);
            tableModel.reload();
       });
       cards.add(detailPanel, "Task Details");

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
        taskListPanel.add(toolbar, BorderLayout.NORTH);

        add(cards, BorderLayout.CENTER);
        showTasks();

        setSize(600,300);
        setLocationRelativeTo(null);
    }

    /**
     * Method that shows the task in the cards layout and
     * labels them
     */
    private void showTasks(){
        cardLayout.show(cards,"Tasks");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BeetleFrame().setVisible(true));
    }


}
