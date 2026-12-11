package ui;

import javax.swing.*;
import java.awt.*;

public class TaskListPanel extends JPanel {
    private JPanel rootPanel;

    public TaskListPanel() {
        setLayout(new BorderLayout());
        add(rootPanel,  BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        JFrame mainFrame = new JFrame("Main Form");
        mainFrame.setContentPane(new TaskListPanel().rootPanel);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(600, 300);
        mainFrame.setLocationRelativeTo(null); // Centers the window on screen
        mainFrame.setVisible(true);

    }


}
