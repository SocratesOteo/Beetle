package data;

import model.AppSettings;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/**
 * Class for the Setting File IO that saves settings info and state
 *
 * @author socrates
 */
public class SettingsFileIO {
    private Path filePath;

    /**
     * Constructor that initializes the SettingsFileIO object
     *
     * @param filePath the path where the data is being stored
     */
    public SettingsFileIO(Path filePath) {
        this.filePath = filePath.toAbsolutePath();
    }

    /**
     * Method that reads the fileIO for the app settings and parses it
     *
     * @return parsed app settings object
     * @throws IOException
     */
    public AppSettings read() throws IOException {
        Properties properties = new Properties();

        try(Reader reader = Files.newBufferedReader(filePath)) {
            properties.load(reader);

            return new AppSettings(
                    Integer.parseInt(properties.getProperty("textSize", "14")),
                    Color.decode(properties.getProperty("backgroundColor", "#F4F8F5")),
                    Color.decode(properties.getProperty("textColor", "#20332B"))
            );

        } catch (NoSuchFileException e) {
            return AppSettings.defaultSettings();
        } catch (IllegalArgumentException e) {
            throw new IOException("Valid settings not found at: " + filePath, e);
        }
    }

    public void write(AppSettings settings) throws IOException {
        Properties properties = new Properties();
        properties.setProperty("textSize", Integer.toString(settings.getTextSize()));
        properties.setProperty("backgroundColor", toHex(settings.getBackgroundColor()));
        properties.setProperty("textColor", toHex(settings.getTextColor()));

        Files.createDirectories(filePath.getParent());
        Path temporaryFile = Files.createTempFile(filePath.getParent(), "settings_", ".tmp");

        try {
            try (Writer writer = Files.newBufferedWriter(temporaryFile)) {
                properties.store(writer, "Beetle Settings");
            }
            Files.move(temporaryFile, filePath,  StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaryFile);
        }

    }

    /**
     * Method that grabs a hex code, and reads it as a string
     * @param color that is being made
     * @return the string of the color
     */
    private String toHex(Color color) {
        return String.format("#%06X", color.getRGB() & 0xFFFFFF);
    }

}
