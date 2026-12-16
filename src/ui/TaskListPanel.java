package ui;

import java.util.UUID;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;


/**
 * Class that represents the TaskList panel page
 * and the Swing visualization methods
 */
public class TaskListPanel extends JPanel {
    private JPanel rootPanel;
    private JTable taskTable;

    /**
     * Task List Panel that is rendered in the application
     *
     * @param model the task list model that shows the task info
     */
    public TaskListPanel(TaskTableModel model) {
        setLayout(new BorderLayout());
        add(rootPanel, BorderLayout.CENTER);
        taskTable.setModel(model);
        taskTable.getColumnModel().getColumn(2).setCellRenderer(
                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table, Object value, boolean isSelected,
                            boolean hasFocus, int row, int column){
                        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                        if (isSelected){
                            return this;
                        }

                        setForeground(table.getForeground());
                        setBackground(table.getBackground());

                        if("HIGH".equals(value)){
                            setForeground(new Color(0x8B302d));
                            setBackground(new Color(0xF9E3E1));
                        } else if("MEDIUM".equals(value)){
                            setForeground(new Color(0x704B0B));
                            setBackground(new Color(0xFFF0D1));
                        } else if("LOW".equals(value)){
                            setForeground(new Color(0x3D5265));
                            setBackground(new Color(0xE8EFF5));
                        }
                        return this;


                    }

                }
        );


    }

    /**
     * Method that filters the selected task by grabbing the id to
     * select the task that is going to be displayed after being clicked
     *
     * @return The selected task id that the user has clicked
     */
    public UUID getSelectedTaskId(){
        int viewRow = taskTable.getSelectedRow();
        if (viewRow == -1) {
            return null;
        }

        int modelRow = taskTable.convertRowIndexToModel(viewRow);
        TaskTableModel model = (TaskTableModel) taskTable.getModel();
        return model.getTaskAt(modelRow).getId();

    }


    public static void main(String[] args) {
        JFrame mainFrame = new JFrame("Main Form");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(600, 300);
        mainFrame.setLocationRelativeTo(null); // Centers the window on screen
        mainFrame.setVisible(true);

    }


}
