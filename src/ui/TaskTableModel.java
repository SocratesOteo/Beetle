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

    @Override
    public int getRowCount() {
        return rows.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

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

    public Task getTaskAt(int modelRow){
        return rows.get(modelRow);
    }

    public void reload(){
        rows = store.findAll();
        fireTableDataChanged();
    }



}
