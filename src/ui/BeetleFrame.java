package ui;

import data.SettingsFileIO;
import data.TaskFileIO;
import data.TaskStore;
import model.AppSettings;
import model.Priority;
import model.Task;

import javax.swing.*;
import javax.swing.text.JTextComponent;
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

    // SettingsFileIO field
    private SettingsFileIO settingsFileIO = new SettingsFileIO(
            Paths.get(System.getProperty("user.home"), ".beetle", "settings.properties")
    );

    // AppSettings field
    private AppSettings settings;

    //Settings panel field
    private SettingsPanel settingsPanel;


    /**
     * Beetle Frame Method that is the main application page
     * and presentation methods
     */
    public BeetleFrame() throws IOException {
        super("Beetle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        store.load();
        settings = settingsFileIO.read();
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

       settingsPanel = new SettingsPanel(this::showTasks, this::applyAndSaveSettings);
       cards.add(settingsPanel, "Settings");

       //toolbar for each task that is being displayed
        JPanel toolbar = getToolbar(taskListPanel, detailPanel, settingsPanel);
        taskListPanel.add(toolbar, BorderLayout.PAGE_START);

        add(cards, BorderLayout.CENTER);
        showTasks();

        setSize(600,300);
        setLocationRelativeTo(null);
        applyAppearance(cards);

    }

    /**
     * Extracted method for the open button for the tasks on the
     * main beetle task methods
     *
     * @param taskListPanel task list panel that displays each task
     * @param detailPanel details panels functionality for the task
     * @param settingsPanel settings panel for the settinngs button and functionality
     * @return the toolbar for the task
     */
    private JPanel getToolbar(TaskListPanel taskListPanel, TaskDetailPanel detailPanel, SettingsPanel settingsPanel) {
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

        JButton settingsButton = new JButton("Settings");
        settingsButton.addActionListener(e -> {
            cardLayout.show(cards, "Settings");
        });


        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEADING, 8, 4));
        toolbar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0xCCDCD2)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)
        ));


        toolbar.add(newTaskButton);
        toolbar.add(openButton);
        toolbar.add(settingsButton);
        return toolbar;
    }

    /**
     * Method that shows the task in the cards layout and
     * labels them
     */
    private void showTasks(){
        cardLayout.show(cards,"Tasks");
    }

    /**
     * Method that shows the settings in the settings panel
     */
    public void showSettings() {
        settingsPanel.showSettings(settings);
        cardLayout.show(cards,"Settings");
    }

    /**
     * Method that saves the settings after they are selected
     *
     * @param updatedSettings settings that are being saved
     */
    public void applyAndSaveSettings(AppSettings updatedSettings) {
        try {
            settingsFileIO.write(updatedSettings);
            settings = updatedSettings;
            applyAppearance(cards);
            settingsPanel.showSettings(settings);
        } catch (IOException e){
            JOptionPane.showMessageDialog(this,
                    "Settings could not be saved.\n" + e.getMessage());
        }
    }

    /**
     * Method that applies the appearance for the app settings
     * @param component that is being changed
     */
    private void applyAppearance(Component component){
        if (component instanceof JPanel || component instanceof JViewport
        || component instanceof JTable || component instanceof JTextComponent) {
            component.setBackground(settings.getBackgroundColor());
        }

        if(component.getFont() != null) {
            component.setFont(component.getFont().deriveFont((float) settings.getTextSize()));
        }

        if (component instanceof JLabel || component instanceof JTable
            || component instanceof JTextComponent ) {
            component.setForeground(settings.getTextColor());
        }

        if (component instanceof JTable){
            JTable table = (JTable) component;
            table.setRowHeight(table.getFontMetrics(table.getFont()).getHeight() + 8);
        }

        if (component instanceof Container){
            for (Component child : ((Container) component).getComponents()){
                applyAppearance(child);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->{
            try {
                new BeetleFrame().setVisible(true);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Could not load Beetle data.\n" + e.getMessage());
            }
        });
    }


}
