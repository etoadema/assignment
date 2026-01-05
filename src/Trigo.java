class Trigo { // Triangle
    private aitu_task.Vec2 p1, p2, p3;

    public Trigo(aitu_task.Vec2 a, aitu_task.Vec2 b, aitu_task.Vec2 c) {
        this.p1 = a;
        this.p2 = b;
        this.p3 = c;
    }

    public double area() {
        return Math.abs(p1.getX() * (p2.getY() - p3.getY()) + p2.getX() * (p3.getY() - p1.getY()) + p3.getX() * (p1.getY() - p2.getY())) / 2.0;
    }

    public boolean hasPoint(aitu_task.Vec2 p) {
        double fullArea = this.area();
        double a1 = new Trigo(p, p2, p3).area();
        double a2 = new Trigo(p1, p, p3).area();
        double a3 = new Trigo(p1, p2, p).area();
        return Math.abs(fullArea - (a1 + a2 + a3)) < 0.0001;
    }
}
