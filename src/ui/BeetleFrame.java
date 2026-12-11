package ui;

import javax.swing.*;
import java.awt.*;

public class BeetleFrame extends JFrame {
    private CardLayout cardlayout =  new CardLayout();
    private JPanel cards = new JPanel(cardlayout);

    public BeetleFrame() {
        super("Beetle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cards.add(new TaskListPanel(), "Tasks");
        add(cards, BorderLayout.CENTER);



    }



}
