package ui;

import model.AppSettings;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class SettingsPanel extends JPanel {
    private JPanel rootPanel;
    private JComboBox textSizeBox;
    private JButton backgroundButton;
    private JButton textColorButton;
    private JLabel previewLabel;
    private JButton defaultsButton;
    private JButton applyButton;
    private JButton backButton;
    private Color backgroundColor;
    private Color textColor;

    /**
     * Method that initializes the settings page and functionality
     *
     * @param goBack go back function to go back to the main page
     * @param applySettings settings state that make sure settings have been done
     */
    public SettingsPanel(Runnable goBack, Consumer<AppSettings> applySettings) {
        setLayout(new BorderLayout());
        add(rootPanel, BorderLayout.CENTER);

        for (int size : new int[]{12, 14, 16, 18, 20}) {
            textSizeBox.addItem(size);
        }

        previewLabel.setOpaque(true);
        showSettings(AppSettings.defaultSettings());

        textSizeBox.addActionListener(e -> previewSettings());

        backgroundButton.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Background Color", backgroundColor);
            if (chosen != null) {
                backgroundColor = chosen;
                previewSettings();
            }
        });

        textColorButton.addActionListener(e -> {
            Color chosen = JColorChooser.showDialog(this, "Text Color", textColor);
            if (chosen != null) {
                textColor = chosen;
                previewSettings();
            }
        });

        defaultsButton.addActionListener(e -> {
            restoreDefaults();
        });

        backButton.addActionListener(e -> goBack.run());
        applyButton.addActionListener(e ->
            applySettings.accept(new AppSettings(
                    (Integer) textSizeBox.getSelectedItem(), backgroundColor, textColor
            )));


    }

    /**
     * Method that shows the selected settings
     * @param settings that are being shown
     */
    public void showSettings(AppSettings settings) {
        backgroundColor = settings.getBackgroundColor();
        textColor = settings.getTextColor();
        textSizeBox.setSelectedItem(settings.getTextSize());
        previewSettings();
    }

    /**
     * Method that shows the preview settings
     */
    public void previewSettings() {
        int size = (Integer)  textSizeBox.getSelectedItem();
        previewLabel.setFont(previewLabel.getFont().deriveFont((float) size));
        previewLabel.setBackground(backgroundColor);
        previewLabel.setForeground(textColor);
    }

    /**
     * Method that restores the default settings to the defaults
     */
    private void restoreDefaults() {
        showSettings(AppSettings.defaultSettings());
    }



}
