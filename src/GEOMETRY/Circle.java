package GEOMETRY;

public class Circle {
    private double x, y, radius;

    public Circle() {
        this(0, 0, 1);
    }

    public Circle(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public boolean contains(double px, double py) {
        return new Point(x, y).distance(px, py) < radius;
    }

    public boolean contains(Circle c) {
        double d = new Point(x, y).distance(c.x, c.y);
        return d + c.radius <= radius;
    }

    public boolean overlaps(Circle c) {
        double d = new Point(x, y).distance(c.x, c.y);
        return d < (radius + c.radius) && !contains(c) && !c.contains(this);
    }
}
