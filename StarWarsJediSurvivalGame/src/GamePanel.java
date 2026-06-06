import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private int playerX = 200;
    private int playerY = 380; 
    private int playerVelocityY = 0;
    private boolean isJumping = false;
    private final int groundY = 405; 

    private boolean isAttacking = false;
    private boolean isSwordSwinging = false;
    private int attackDuration = 0;
    private double rotationAngle = 0;

    private boolean isGameOver = false;
    private boolean isVictory = false;

    private Image playerImage;
    private Image backgroundImage;
    private Image falconImage;
    private Image r2d2Image;
    private Image babyYodaImage; 

    private List<Enemy> activeEnemies = new ArrayList<>();
    private Queue<String> enemyQueue;

    private Timer gameLoopTimer;
    private int frameCount = 0;
    private int spawnInterval = 90;
    private int totalGameTime = 0;

    private JButton retryButton;

    private final int enemyGroundY = 415; 

    public GamePanel() {
        setupGame();
    }

    private void setupGame() {
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        playerImage = new ImageIcon("res/player.png").getImage();
        backgroundImage = new ImageIcon("res/background.png").getImage();
        falconImage = new ImageIcon("res/falcon.png").getImage();
        r2d2Image = new ImageIcon("res/r2d2.png").getImage();
        babyYodaImage = new ImageIcon("res/babyyoda.png").getImage();

        EnemyTree tree = new EnemyTree();
        enemyQueue = tree.getEnemyWaveQueue();

        frameCount = 0;
        totalGameTime = 0;
        spawnInterval = 90;
        isGameOver = false;
        isVictory = false;
        isAttacking = false;
        isSwordSwinging = false;
        rotationAngle = 0;
        isJumping = false;
        playerVelocityY = 0;
        activeEnemies.clear();

        if (retryButton != null) {
            remove(retryButton);
        }

        gameLoopTimer = new Timer(16, this);
        gameLoopTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Arka plan
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);

        // Millenium Falcon
        g.drawImage(falconImage, 20, 20, 200, 180, null);

        // R2D2
        g.drawImage(r2d2Image, 20, 345, 190, 190, null);

        // Baby Yoda
        g.drawImage(babyYodaImage, 20, 345, 100, 100, null);

        if (isGameOver || isVictory) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            if (isVictory) {
                g.drawString("Galaksiyi Kurtardın!", 320, 250);
            } else {
                g.setColor(Color.RED);
                g.drawString("Yenildin", 300, 250);
            }
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = playerX + 35;
        int centerY = playerY + 35;

        AffineTransform old = g2.getTransform();

        g2.translate(centerX, centerY);
        g2.rotate(Math.toRadians(rotationAngle));
        g2.translate(-centerX, -centerY);

        g2.drawImage(playerImage, playerX, playerY, 120, 145, null);

        g2.setTransform(old);

        for (Enemy enemy : activeEnemies) {
            enemy.draw(g);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isGameOver || isVictory) return;

        frameCount++;
        totalGameTime++;

        if (frameCount >= spawnInterval && !enemyQueue.isEmpty()) {
            String enemyName = enemyQueue.poll();
            int spawnX = 800;
            int spawnY = enemyGroundY;
            activeEnemies.add(new Enemy(enemyName, spawnX, spawnY));
            frameCount = 0;
        }

        if (totalGameTime % 600 == 0 && spawnInterval > 30) {
            spawnInterval -= 10;
        }

        if (isSwordSwinging) {
            rotationAngle += 5;
            if (rotationAngle >= 0) {
                rotationAngle = 0;
                isSwordSwinging = false;
            }
        }

        if (isAttacking) {
            attackDuration++;
            if (attackDuration >= 30) {
                isAttacking = false;
                attackDuration = 0;
            }
        }

        if (isJumping) {
            playerVelocityY += 1;
            playerY += playerVelocityY;

            if (playerY >= groundY) {
                playerY = groundY;
                playerVelocityY = 0;
                isJumping = false;
            }
        }

        for (Enemy enemy : activeEnemies) {
            if (enemy.isAlive) {
                enemy.moveDown();

                if (Math.abs(enemy.x - playerX) < 30 && Math.abs(enemy.y - playerY) < 40) {
                    endGame(false);
                }

                if (isAttacking) {
                    if (Math.abs(enemy.x - (playerX + 60)) < 60 && Math.abs(enemy.y - (playerY + 35)) < 50) {
                        enemy.isAlive = false;
                    }
                }
            }
        }

        if (enemyQueue.isEmpty() && allEnemiesDefeated()) {
            endGame(true);
        }

        if (totalGameTime >= 3600) {
            if (!isVictory) {
                endGame(false);
            }
        }

        repaint();
    }

    private void endGame(boolean victory) {
        isGameOver = !victory;
        isVictory = victory;
        gameLoopTimer.stop();
        showRetryButton();
    }

    private void showRetryButton() {
        retryButton = new JButton("Yeniden");
        retryButton.setBounds(350, 300, 100, 40);
        retryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                remove(retryButton);
                setupGame();
                repaint();
            }
        });
        setLayout(null);
        add(retryButton);
        repaint();
    }

    private boolean allEnemiesDefeated() {
        for (Enemy enemy : activeEnemies) {
            if (enemy.isAlive) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (isGameOver || isVictory) return;

        int code = e.getKeyCode();

        if (code == KeyEvent.VK_A) playerX -= 5;
        if (code == KeyEvent.VK_D) playerX += 5;
        if (code == KeyEvent.VK_W && !isJumping) {
            isJumping = true;
            playerVelocityY = -15;
        }

        if (code == KeyEvent.VK_SPACE) {
            isAttacking = true;
            isSwordSwinging = true;
            attackDuration = 0;
            rotationAngle = -45;
        }

        keepPlayerInBounds();
    }

    private void keepPlayerInBounds() {
        if (playerX < 0) playerX = 0;
        if (playerX > getWidth() - 70) playerX = getWidth() - 70;
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
