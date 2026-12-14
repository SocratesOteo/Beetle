package data;

import model.Priority;
import model.Task;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDate;
import java.util.*;

/**
 * Class that handles the File saving and calling management
 *
 * @author socrates
 */
public class TaskFileIO {
    private Path filePath;

    /**
     * Constructor for that reads the filePath and initializes a new fileIO object
     * @param filePath the file path to the file being read.
     */
    public TaskFileIO(Path filePath) {
        this.filePath = filePath.toAbsolutePath();
    }

    /**
     * Method that reads through the file and grabs the properies of the file
     * using the Properties class from the Java API
     *
     * @return a list of tasks where each task is parsed from a file.
     * @throws IOException if the file cannot be read or the file cannot be found.
     */
    public List<Task> read() throws IOException {
        Properties properties = new Properties();

        try (Reader reader = Files.newBufferedReader(filePath)) {
            properties.load(reader);
        } catch(NoSuchFileException e) {
            return new ArrayList<>();
        }catch(IllegalArgumentException e) {
            throw new IOException("Invalid file path: "  + filePath, e);
        }

        List<Task> tasks = new ArrayList<>();
        String savedIds = properties.getProperty("Task.ids", "");

        if (savedIds.isEmpty()){
            return tasks;
        }

        try{
            for(String savedId : savedIds.split(",")){
                UUID id = UUID.fromString(savedId);
                String key = "Task." + id + ".";
                String date = properties.getProperty(key + "dueDate", "");

                tasks.add(new Task(
                        id,
                        properties.getProperty(key + "title", ""),
                        properties.getProperty(key + "description", ""),
                        properties.getProperty(key + "notes", ""),
                        Priority.valueOf(properties.getProperty(key + "priority", "")),
                        date.isEmpty() ? null : LocalDate.parse(date),
                        Instant.parse(properties.getProperty(key + "lastEdited", "")),
                        Boolean.parseBoolean(properties.getProperty(key+ "completed"))
                ));

            }
        }catch(IllegalArgumentException | DateTimeException e) {
            throw new IOException("Invalid Task Data in "  + filePath, e);
        }

        return tasks;

    }


    // using a string joiner to output from the stream and create directories of files to store data

    /**
     * Method using a string joiner to output from the stream
     * and create directories of the files to store the data files
     *
     * @param tasks the tasks being parsed and written in the stream
     * @throws IOException if the file cannot be read or found
     */
    public void write(List<Task> tasks) throws IOException {
        Properties properties = new Properties();
        StringJoiner ids = new StringJoiner(",");

        for (Task task : tasks) {
            ids.add(task.getId().toString());
            String key = "Task." + task.getId() + ".";

            properties.setProperty(key + "title", task.getTitle());
            properties.setProperty(key + "description", task.getDescription());
            properties.setProperty(key + "notes", task.getNotes());
            properties.setProperty(key + "priority", task.getPriority().name());
            properties.setProperty(key + "dueDate",
                    task.getDueDate() == null ? "" :  task.getDueDate().toString());
            properties.setProperty(key + "lastEdited", task.getLastEdited().toString());
            properties.setProperty(key + "completed", Boolean.toString(task.isCompleted()));

        }

        properties.setProperty("Task.ids", ids.toString());

        Files.createDirectories(filePath.getParent());
        Path temporaryFile = Files.createTempFile(filePath.getParent(), "tasks-", ".tmp");

        try {
            try (Writer writer = Files.newBufferedWriter(temporaryFile)) {
                properties.store(writer, "Beetle tasks");
            }

            try {
                Files.move(temporaryFile, filePath, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporaryFile, filePath, StandardCopyOption.REPLACE_EXISTING);
            }

        } finally {
            Files.deleteIfExists(temporaryFile);
        }

    }





}
