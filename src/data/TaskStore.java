package data;

import model.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Class that will be used to store the Task in List of type task
 * that has methods to call the task by id, and where to save the task
 *
 * @author socrates
 */
public class TaskStore {
    private List<Task> tasks = new ArrayList<>();

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    public Optional<Task> findById(UUID id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return Optional.of(task);
            }
        }
        return Optional.empty();
    }

    /**
     * Method that saves the class in the List
     * updates the in-memory list that is later saved to IO
     *
     * @param task task being saved
     */
    public void save(Task task) {
        for (int index = 0; index < tasks.size(); index++) {
            if (tasks.get(index).getId().equals(task.getId())) {
                tasks.set(index, task);
                return;
            }
        }
        tasks.add(task);
    }



}
