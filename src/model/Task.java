package model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.UUID;

/**
 * Class of Task that contains the details for every task that is made
 * from this class the main app is built
 *
 * @author socrates
 */
public class Task {
    private UUID id;
    private String title;
    private String description;
    private String notes;
    private Priority priority;
    private LocalDate dueDate;
    private Instant lastEdited;
    private boolean completed;

    /**
     * Constructor that defines all the main variables needed and used in
     *  a single task
     *
     * @param id the id that is used to call the task or search for it
     * @param title the title of the task or the name
     * @param description the description of the task
     * @param notes the notes that have been written of the task
     * @param priority the priority of the task
     * @param dueDate the date the task needs to be completed by
     * @param lastEdited the date the task was last edited
     * @param completed the completed state of the task
     */
    public Task(UUID id, String title, String description, String notes, Priority priority,
                LocalDate dueDate, Instant lastEdited, boolean completed) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.notes = notes;
        this.priority = priority;
        this.dueDate = dueDate;
        this.lastEdited = lastEdited;
        this.completed = completed;
    }

    /**
     * Method that returns the id of the task
     *
     * @return the id of the Task
     */
    public UUID getId() {
        return id;
    }

    /**
     * Method that sets the id of a task
     *
     * @param id the id that is being used to set the variable
     */
    public void setId(UUID id) {
        this.id = id;
    }

    /**
     * Method that returns that
     * gets the title of the task
     *
     * @return the title of the task
     */
    public String getTitle() {
        return title;
    }

    /**
     * Method that sets the title of the task
     *
     * @param title that is being set on the task
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Method that returns the
     * description typed in by the user in the task
     *
     * @return the description typed out in the task
     */
    public String getDescription() {
        return description;
    }

    /**
     * Method that sets the description in the task
     *
     * @param description the description that is being set in the task
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Method that gets the note for the task
     *
     * @return the notes in the task
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Method that sets the notes written by the user
     *
     * @param notes the notes being set in the description
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Method that returns the priority status in the task
     *
     * @return the priority status in the task
     */
    public Priority getPriority() {
        return priority;
    }

    /**
     * Method that sets the priority of the task
     * @param priority the priority being set
     */
    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    /**
     * Method that gets the due date of the task
     *
     * @return the due date of the task
     */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Method that sets the due date of the task
     *
     * @param dueDate the due date being set
     */
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Method that returns the last edited date of the task
     *
     * @return the date the task was last edited
     */
    public Instant getLastEdited() {
        return lastEdited;
    }

    /**
     * Method that sets the last edited date
     *
     * @param lastEdited date when the task was last edited
     */
    public void setLastEdited(Instant lastEdited) {
        this.lastEdited = lastEdited;
    }

    /**
     * Method that gets a boolean value to show if the task
     * has been completed
     *
     * @return the completed status
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Method that sets the completed status
     *
     * @param completed a boolean value that is being set
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public static void validTitle(String title) throws InputMismatchException {
        //TODO Finish method that checks if the title is empty.

    }




}
