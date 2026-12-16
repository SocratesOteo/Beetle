package data;

import model.Task;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Class that will be used to store the Task in List of type task
 * that has methods to call the task by id, and where to save the task
 * and a method to look for it
 *
 * @author socrates
 */
public class TaskStore {
    private List<Task> tasks = new ArrayList<>();
    private TaskFileIO fileIO;

    /**
     * Task store constructor that requires an object of TaskFileIO to be
     * initialized
     * @param fileIO the file being used to save the task store data
     */
    public TaskStore(TaskFileIO fileIO) {
        this.fileIO = fileIO;
    }

    /**
     * Method that loads the task data from teh fileIO
     *
     * @throws IOException if the file being loaded cannot be found or loaded properly
     */
    public void load() throws IOException {
        List<Task> loadedTasks = fileIO.read();
        tasks.clear();
        tasks.addAll(loadedTasks);
    }




    /**
     * Method that looks for and returns a copy of the
     * whole ArrayList of tasks
     *
     * @return the tasks in a ArrayList
     */
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    /**
     * Method that looks for the task in the ArrayList declared in the
     * findAll method using the id
     * @param id the id being used to search task
     * @return the task found by the id
     */
    public Optional<Task> findById(UUID id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return Optional.of(task);
            }
        }
        return Optional.empty();
    }

    /**
     * Method that saves the task data to a file that is written to
     *
     * @param task being saved and written to the file
     * @throws IOException if file cannot be found or file cannot be read.
     */
    public void save(Task task) throws IOException {
        List<Task> updatedTasks = new ArrayList<>(tasks);
        updatedTasks.removeIf(existingTask -> existingTask.getId().equals(task.getId()));

        int position = tasks.size();
        for (int index = 0; index < tasks.size(); index++) {
            if (tasks.get(index).getId().equals(task.getId())) {
                position = index;
                break;
            }
        }

        updatedTasks.add(position, task);
        fileIO.write(updatedTasks);
        tasks.clear();
        tasks.addAll(updatedTasks);

    }

    /**
     * Method that looks up the latest task by id and saves it with a new task details
     * checking or unchecking done saves the latest instant/Last Edited.
     *
     * @param id
     * @param completed
     * @throws IOException
     */
    public void setCompleted(UUID id, boolean completed) throws IOException {
        Task task = findById(id).orElseThrow(() ->
                new IllegalArgumentException("No task found with ID: " + id )
        );
        save(new Task(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getNotes(),
                task.getPriority(),
                task.getDueDate(),
                Instant.now(),
                completed
        ));



    }





}
