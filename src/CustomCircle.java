class CustomCircle {
    private double cx, cy, r;

    public CustomCircle(double x, double y, double r) {
        this.cx = x;
        this.cy = y;
        this.r = r;
    }

    public boolean hasPoint(double px, double py) {
        return Math.sqrt(Math.pow(px - cx, 2) + Math.pow(py - cy, 2)) < r;
    }

    public boolean contains(CustomCircle other) {
        double d = Math.sqrt(Math.pow(other.cx - cx, 2) + Math.pow(other.cy - cy, 2));
        return d + other.r <= this.r;
    }

    public boolean overlaps(CustomCircle other) {
        double d = Math.sqrt(Math.pow(other.cx - cx, 2) + Math.pow(other.cy - cy, 2));
        return d < (this.r + other.r) && !contains(other);
    }
}
