import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.PathIterator;

//6441753 PID
public class Polygon extends GeometricObject implements PathIterator {
    private Point[] vertices;
    private String description;


    public Polygon(Point[] vertices, String description){
        this.vertices = vertices;
        this.description = description;
    }


    public Polygon(Point[] vertices){
        this.vertices = vertices;
    }


    //Array of vertices with description and colors
    public Polygon(Point[] vertices, String description, Color interiorColor, Color boundaryColor){
        super(interiorColor, boundaryColor);
        this.vertices = vertices;
        this.description = description;
    }


      //Calculates and returns the bounding rectangle of this polygon.

    public Rectangle boundingRectangle()
    {
        // Find min and max x and y coordinates
        double minX = vertices[0].getX();
        double maxX = vertices[0].getX();
        double minY = vertices[0].getY();
        double maxY = vertices[0].getY();

        for (int i = 1; i < vertices.length; i++)
        {
            double x = vertices[i].getX();
            double y = vertices[i].getY();

            if (x < minX) minX = x;
            if (x > maxX) maxX = x;
            if (y < minY) minY = y;
            if (y > maxY) maxY = y;
        }

        // Create and return bounding rectangle
        double width = maxX - minX;
        double height = maxY - minY;

        return new Rectangle(minX, minY, width, height, description);
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    @Override
    public void draw(Graphics g) {
        // Need at least 3 vertices to draw a polygon
        if (vertices.length < 3) return;

        // Create arrays for x and y coordinates
        int[] xPoints = new int[vertices.length];
        int[] yPoints = new int[vertices.length];

        for (int i = 0; i < vertices.length; i++)
        {
            xPoints[i] = (int) vertices[i].getX();
            yPoints[i] = (int) vertices[i].getY();
        }

        // Draw filled polygon with interior color
        g.setColor(getInteriorColor());
        g.fillPolygon(xPoints, yPoints, vertices.length);

        // Draw boundary with boundary color
        g.setColor(getBoundaryColor());
        g.drawPolygon(xPoints, yPoints, vertices.length);
    }

    public boolean intersects (Polygon other) {
        for (int i = 0; i < vertices.length; i++) {
            Point a1 = vertices[i];
            Point a2 = vertices[(i + 1) % vertices.length];
            for (int j = 0; j < other.vertices.length; j++) {
                Point b1 = other.vertices[j];
                Point b2 = other.vertices[(j + 1) % other.vertices.length];
                if (linesIntersect(a1, a2, b1, b2)) return true;
            }
        }
        return false;
    }

    private boolean linesIntersect(Point p1, Point p2, Point q1, Point q2) {
        return Line2D.linesIntersect(
                p1.getX(), p1.getY(), p2.getX(), p2.getY(),
                q1.getX(), q1.getY(), q2.getX(), q2.getY()
        );
    }


    public Point[] getVertices() {
        return vertices;
    }


    @Override
    public int getWindingRule() {
        return 0;
    }

    @Override
    public boolean isDone() {
        return false;
    }

    @Override
    public void next() {

    }

    @Override
    public int currentSegment(float[] coords) {
        return 0;
    }

    @Override
    public int currentSegment(double[] coords) {
        return 0;
    }

    public void translate(double dx, double dy) {
        for (Point v : vertices) {
            v.setX(v.getX() + dx);
            v.setY(v.getY() + dy);
        }
    }


}

