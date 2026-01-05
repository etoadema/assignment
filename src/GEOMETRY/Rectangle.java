package GEOMETRY;

public class Rectangle {
    private double x, y, width, height;

    public Rectangle() {
        this(0, 0, 1, 1);
    }

    public Rectangle(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.width = w;
        this.height = h;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public boolean contains(double px, double py) {
        return Math.abs(px - x) < width / 2 && Math.abs(py - y) < height / 2;
    }

    public boolean contains(Rectangle r) {
        return (Math.abs(r.x - x) + r.width / 2 <= width / 2) && (Math.abs(r.y - y) + r.height / 2 <= height / 2);
    }

    public boolean overlaps(Rectangle r) {
        return Math.abs(x - r.x) < (width + r.width) / 2 && Math.abs(y - r.y) < (height + r.height) / 2;
    }
}
