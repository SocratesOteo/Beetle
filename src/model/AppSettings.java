package model;

import java.awt.*;

/**
 * Class that includes the setting for the app
 * which will be used in the Setting page
 *
 * @author socrates
 */
public class AppSettings {
    private int textSize;
    private Color backgroundColor;
    private Color textColor;

    /**
     * Constructor that initializes the AppSetting object
     *
     * @param textSize the size of the text
     * @param backgroundColor the color of the background
     * @param textColor the color of the text
     */
    public AppSettings(int textSize, Color backgroundColor, Color textColor) {
        this.textSize = textSize;
        this.backgroundColor = backgroundColor;
        this.textColor = textColor;
    }

    /**
     * Method that establishes the default settings
     * @return the default settings
     */
    public static AppSettings defaultSettings(){
        return new AppSettings(14, new Color(0xF4F8F5), new Color(0x20332B));
    }

    /**
     * Method that gets the size of the text
     * @return the size of the text
     */
    public int getTextSize() {
        return textSize;
    }

    /**
     * Method that gets the background colors
     * @return the background color
     */
    public Color getBackgroundColor() {
        return backgroundColor;
    }

    /**
     * Method that gets the Text Color
     * @return the text color
     */
    public Color getTextColor() {
        return textColor;
    }
}
