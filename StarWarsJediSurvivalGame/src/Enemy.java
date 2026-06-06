import javax.swing.*;
import java.awt.*;

public class Enemy {
    String name;
    int x, y;
    boolean isAlive = true;
    private Image enemyImage;
    private int width;
    private int height;

    public Enemy(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.isAlive = true;

        // Darth Vader ve Stormtrooper
        if (name.equalsIgnoreCase("Darth Vader")) {
            enemyImage = new ImageIcon("res/darthvader.png").getImage();
            width = 100;
            height = 100;
        } else {
            enemyImage = new ImageIcon("res/stormtrooper.png").getImage();
            width = 65;
            height = 85;
        }
    }

    public void moveDown() {
        x -= 2; 
    }

    public void draw(Graphics g) {
        if (!isAlive) return;
        g.drawImage(enemyImage, x, y, width, height, null);
    }
}
