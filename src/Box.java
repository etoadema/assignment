class Box { // Rectangle
    private double x, y, w, h;

    public Box(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public boolean hasPoint(double px, double py) {
        return Math.abs(px - x) <= w / 2 && Math.abs(py - y) <= h / 2;
    }

    public boolean contains(Box other) {
        return (Math.abs(other.x - x) + other.w / 2 <= w / 2) &&
                (Math.abs(other.y - y) + other.h / 2 <= h / 2);
    }

    public boolean overlaps(Box other) {
        return Math.abs(x - other.x) < (w + other.w) / 2 &&
                Math.abs(y - other.y) < (h + other.h) / 2;
    }
}
