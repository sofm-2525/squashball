import java.awt.*;
//6441753 PID
public class Rectangle extends GeometricObject{
    private Point topLeft;
    private double width;
    private double height;
    private String description;


    public Rectangle(){
            topLeft = new Point(0, 0);
            width = 10;
            height = 10;
            description = "";
    }

    public Rectangle(Point topLeft, double width, double height)
    {
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
        this.description = "";
    }

    public Rectangle(Point topLeft, double width, double height, String description){
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
        this.description = description;
    }

    public Rectangle(double x, double y, double width, double height, String description)
    {
        this.topLeft = new Point(x, y);
        this.width = width;
        this.height = height;
        this.description = description;
    }
    //the coordinates are the x,y of the top left corner of the rectangle


    public boolean contains(Point p){
        double x = p.getX();
        double y = p.getY();

        double left = topLeft.getX();
        double right = topLeft.getX() + width;
        double top = topLeft.getY();
        double bottom = topLeft.getY() + height;

        return (x >= left && x <= right && y >= top && y <= bottom);
    } //this methods checks that the point is inside the bounds of the rectangle

    @Override
    public void draw(Graphics g) {
        // Draw filled rectangle with interior color
        g.setColor(getInteriorColor());
        g.fillRect((int) topLeft.getX(), (int) topLeft.getY(), (int) width, (int) height);

        // Draw boundary with boundary color
        g.setColor(getBoundaryColor());
        g.drawRect((int) topLeft.getX(), (int) topLeft.getY(), (int) width, (int) height);
    }

    public String getDescription() {
        return description;
    }

    public double getHeight(){
        return height;
    }

    public Point topLeft(){
        return topLeft;
    }

    public double getWidth(){
        return width;
    }



    public void setDescription(String description)
    {
        this.description = description;
    }

    public void setHeight(double height)
    {
        this.height = height;
    }

    public void setTopLeft(Point topLeft)
    {
        this.topLeft = topLeft;
    }

    public void setWidth(double width)
    {
        this.width = width;
    }

    @Override
    public String toString()
    {
        return "RECTANGLE: TopLeft=" + topLeft.toString() +
                " Width=" + width + " Height=" + height +
                " Description=" + description + " " + super.toString();
    }
}


