
import javax.swing.*;

public class GameWindow extends JFrame {
    public GameWindow() {
        setTitle("Star Wars Jedi Survival");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        GamePanel panel = new GamePanel();
        add(panel);

        setVisible(true);
    }
}
