package ui;

import data.TaskStore;
import model.Task;

import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 * Class that includes methods and functionality that address the task
 * data and state and how they are displayed.
 *
 * @author socrates
 */
public class TaskTableModel extends AbstractTableModel {
    private String[] columns = {"Done", "Task", "priority", "Complete by"};
    private TaskStore store;
    private List<Task> rows;

    public TaskTableModel(TaskStore store) {
        this.store = store;
        rows = store.findAll();
    }

    /**
     * Method that gets the amount of rows
     * of tasks in the list
     *
     * @return the size of the rows
     */
    @Override
    public int getRowCount() {
        return rows.size();
    }

    /**
     * Method that gets the length of the columns where
     * they are going to be displayed.
     *
     * @return the length of the columns
     */
    @Override
    public int getColumnCount() {
        return columns.length;
    }

    /**
     * Method that gets the name of the column in the task to
     * be displayed for the task
     * @param column  the column being queried
     * @return the name of the column being called
     */
    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    /**
     * Method that gets the correct type of the column
     *
     * @param column  the column being queried
     * @return the type of the column usually a more adult class (Integer, Boolean, String)
     */
    @Override
    public Class<?> getColumnClass(int column) {
        return column == 0 ? Boolean.class : String.class;
    }

    /**
     * Method that searches for and returns one of the
     * variables of the specific task object
     *
     * @param row        the row whose value is to be queried
     * @param column     the column whose value is to be queried
     * @return  the variable searched for ex.(Title, isCompleted, getPriority, etc...)
     */
    @Override
    public Object getValueAt(int row, int column) {
        Task task = getTaskAt(row);
        return switch (column) {
            case 0 -> task.isCompleted();
            case 1 -> task.getTitle();
            case 2 -> task.getPriority().name();
            case 3 -> task.getDueDate() == null ? "" : task.getDueDate().toString();
            default -> throw new IndexOutOfBoundsException("Column: " + column);
        };

    }

    /**
     * Method to filter through and return a task in the List
     * at a called row
     * @param modelRow the row where the task is being called from
     * @return the task number to identify the location of the task in the List
     */
    public Task getTaskAt(int modelRow){
        return rows.get(modelRow);
    }

    /**
     * A method that does not return anything and is used
     * to reload the state of the tasks
     *
     */
    public void reload(){
        rows = store.findAll();
        fireTableDataChanged();
    }



}
