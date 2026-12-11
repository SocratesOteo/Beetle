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

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Instant getLastEdited() {
        return lastEdited;
    }

    public void setLastEdited(Instant lastEdited) {
        this.lastEdited = lastEdited;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public static void validTitle(String title) throws InputMismatchException {
        //TODO Finish method that checks if the title is empty.

    }




}
