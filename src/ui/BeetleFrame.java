package ui;

import javax.swing.*;
import java.awt.*;

public class BeetleFrame extends JFrame {
    private CardLayout cardLayout =  new CardLayout();
    private JPanel cards = new JPanel(cardLayout);

    public BeetleFrame() {
        super("Beetle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cards.add(new TaskListPanel(), "Tasks");
        add(cards, BorderLayout.CENTER);
        showTasks();

        setSize(600,300);
        setLocationRelativeTo(null);
    }

    private void showTasks(){
        cardLayout.show(cards,"Tasks");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BeetleFrame().setVisible(true));
    }


}
