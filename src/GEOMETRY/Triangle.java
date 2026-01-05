package GEOMETRY;

public class Triangle {
    private Point p1, p2, p3;
    public Triangle() {
        this.p1 = new Point(0, 0);
        this.p2 = new Point(1, 1);
        this.p3 = new Point(2, 5);
    }
    public Triangle(Point a, Point b, Point c) {
        this.p1 = a;
        this.p2 = b;
        this.p3 = c;
    }
    public double getArea() {
        return Math.abs(p1.getX()*(p2.getY()-p3.getY()) + p2.getX()*(p3.getY()-p1.getY()) + p3.getX()*(p1.getY()-p2.getY())) / 2.0;
    }
    public double getPerimeter() {
        return p1.distance(p2) + p2.distance(p3) + p3.distance(p1); }
    public boolean contains(Point p) {
        double total = this.getArea();
        double a1 = new Triangle(p, p2, p3).getArea();
        double a2 = new Triangle(p1, p, p3).getArea();
        double a3 = new Triangle(p1, p2, p).getArea();
        return Math.abs(total - (a1 + a2 + a3)) < 0.0001;
    }
}
