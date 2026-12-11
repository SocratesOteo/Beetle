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
     * Constructor that implements the base settings for the main view of the apps
     *
     *
     */
    public AppSettings() {
        this.textSize = 16;
        this.backgroundColor = new Color(0, 10, 0, 0);
        this.textColor = new Color(232, 246, 250, 0);
    }




}
