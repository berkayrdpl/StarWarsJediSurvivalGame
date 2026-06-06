
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Star Wars Jedi Survival");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        frame.add(panel);
        panel.setLayout(new BorderLayout());

        JButton startButton = new JButton("Güç Seninle Olsun!");
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(startButton, BorderLayout.CENTER);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new GameWindow();
            }
        });

        frame.setVisible(true);
    }
}

