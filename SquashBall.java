import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.util.Random;


import static java.awt.geom.Path2D.intersects;

/**
 * Implements a squash ball (class skeleton).
 *
 * @author Antonio Hernandez
 */
public class SquashBall implements Runnable
{

    private boolean playing = true;
    private Vector[] direction;
    private int currentDirection;
    private java.awt.image.BufferedImage image;
    private int panelWidth = 600, panelHeight = 600;
    private Player player;
    private int score = 0;

    private Polygon squashBall; //squash ball represented as a regular polygon


    /**
     * Parameterized constructor.
     */
    public SquashBall(Polygon b)
    {
		//TO IMPLEMENT
        this.squashBall = b;

        // Initialize 8 possible movement directions (like N, NE, E, SE, etc.)
        direction = new Vector[8];
        direction[0] = new Vector(0, -4);   // up
        direction[1] = new Vector(3, -3);   // up-right
        direction[2] = new Vector(4, 0);    // right
        direction[3] = new Vector(3, 3);    // down-right
        direction[4] = new Vector(0, 4);    // down
        direction[5] = new Vector(-3, 3);   // down-left
        direction[6] = new Vector(-4, 0);   // left
        direction[7] = new Vector(-3, -3);  // up-left

        currentDirection = 1; // start diagonally up-right by default

        try {
            image = ImageIO.read(new File("ball.jpeg"));
        } catch (IOException e) {
            System.out.println("Ball image not found!");
        }

        playing = true;
    }

    /**
     * Associate this ball with the player and field boundaries.
     */
    public void setGameParams(Player p, int width, int height) {
        this.player = p;
        this.panelWidth = width;
        this.panelHeight = height;
    }


    /**
     * Change current vector direction to a random direction.
     */
    public void changeDirection()
    {
		//TO IMPLEMENT
        Random rand = new Random();
        currentDirection = rand.nextInt(direction.length);
    }

    @Override
    /**
     * Life loop of this ball.
     */
    public void run()
    {
        while (playing)
        {
            Globals.delay(5);

            //TO IMPLEMENT
            while (playing) {
                Globals.delay(10);

                // Move the ball according to its current direction
                Vector v = direction[currentDirection];
                for (Point vertex : squashBall.getVertices()) {
                    vertex.setX(vertex.getX() + v.getX());
                    vertex.setY(vertex.getY() + v.getY());
                }

                // Check collisions with walls and player
                Rectangle bounds = squashBall.boundingRectangle();

                // Bounce off walls
                if (bounds.topLeft().getX() <= 0 || bounds.topLeft().getX() + bounds.getWidth() >= panelWidth) {
                    v.setX(-v.getX());
                    changeDirection();
                }
                if (bounds.topLeft().getY() <= 0) {
                    v.setY(-v.getY());
                    changeDirection();
                }

                // Collision with player
                if (intersects(squashBall, player)) {
                    v.setY(-Math.abs(v.getY())); // always bounce upward
                    score++;
                    changeDirection();
                }

                // Bottom wall (game over)
                if (bounds.topLeft().getY() + bounds.getHeight() >= panelHeight) {
                    playing = false;
                    javax.swing.JOptionPane.showMessageDialog(null, "Game Over! Score: " + score);
                    System.exit(0);
                }
            }

        }

        System.exit(0);
    }

    private boolean intersects(Polygon p1, Polygon p2) {
        Point[] v1 = p1.getVertices();
        Point[] v2 = p2.getVertices();
        for (int i = 0; i < v1.length; i++) {
            Point a1 = v1[i];
            Point a2 = v1[(i + 1) % v1.length];
            for (int j = 0; j < v2.length; j++) {
                Point b1 = v2[j];
                Point b2 = v2[(j + 1) % v2.length];
                if (java.awt.geom.Line2D.linesIntersect(
                        a1.getX(), a1.getY(), a2.getX(), a2.getY(),
                        b1.getX(), b1.getY(), b2.getX(), b2.getY()))
                    return true;
            }
        }
        return false;
    }


    /**
     * Squash game stops.
     */
    public void stopGame()
    {
        playing = false;
    }

    /**
     * Draws the squash ball.
     */
    public void draw(Graphics g)
    {
        squashBall.draw(g);
    }

}
