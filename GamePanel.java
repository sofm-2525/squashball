import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class GamePanel extends JPanel {
    private Player player;
    private SquashBall ball;
    private BufferedImage background;

    public GamePanel() {
        setFocusable(true);
        setPreferredSize(new Dimension(600, 600));

        try {
            background = ImageIO.read(new File("court.jpeg"));
        } catch (Exception e) {
            System.out.println("Background not found!");
        }

        // Initialize player
        Point[] paddleVertices = {
                new Point(250, 550),
                new Point(350, 550),
                new Point(350, 570),
                new Point(250, 570)
        };
        player = new Player(paddleVertices);

        // Initialize ball
        Point[] ballVertices = new Point[8];
        int centerX = 300, centerY = 300, radius = 10;
        for (int i = 0; i < 8; i++) {
            double angle = i * Math.PI * 2 / 8;
            ballVertices[i] = new Point(centerX + radius * Math.cos(angle),
                    centerY + radius * Math.sin(angle));
        }
        Polygon ballPolygon = new Polygon(ballVertices);
        ball = new SquashBall(ballPolygon);
        ball.setGameParams(player, 600, 600);

        Thread ballThread = new Thread(ball);
        ballThread.start();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> player.moveLeft();
                    case KeyEvent.VK_RIGHT -> player.moveRight();
                }
                repaint();
            }
        });

        Timer timer = new Timer(15, e -> repaint());
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (background != null) g.drawImage(background, 0, 0, getWidth(), getHeight(), null);
        player.draw(g);
        ball.draw(g);
    }
}

