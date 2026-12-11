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
        cards.add(new TaskListPanel(tableModel), "Tasks");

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
