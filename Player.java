import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Player extends Polygon {
    private BufferedImage image;
    private int speed = 10;

    public Player(Point[] vertices) {
        super(vertices);
        try {
            image = ImageIO.read(new File("paddle.jpg"));
        } catch (IOException e) {
            System.out.println("Player image not found!");
        }
    }

    public void moveLeft() {
        translate(-speed, 0);
    }

    public void moveRight() {
        translate(speed, 0);
    }

    // Adds translation support to your Polygon
    public void translate(double dx, double dy) {
        for (Point v : getVertices()) {
            v.setX(v.getX() + dx);
            v.setY(v.getY() + dy);
        }
    }

    @Override
    public void draw(Graphics g) {
        if (image != null) {
            Rectangle bounds = boundingRectangle();
            g.drawImage(image, (int) bounds.topLeft().getX(), (int) bounds.topLeft().getY(),
                    (int) bounds.getWidth(), (int) bounds.getHeight(), null);
        } else {
            super.draw(g);
        }
    }
}
