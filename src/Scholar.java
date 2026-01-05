class Scholar {
    private int id;
    private String fName, lName;
    private double[] grades = new double[0];
    private static int counter = 250001;

    public Scholar(String fn, String ln) {
        this.id = counter++;
        this.fName = fn;
        this.lName = ln;
    }

    public void pushGrade(double g) {
        double[] next = new double[grades.length + 1];
        System.arraycopy(grades, 0, next, 0, grades.length);
        next[grades.length] = g;
        grades = next;
    }

    public double gpa() {
        if (grades.length == 0) return 0;
        double s = 0;
        for (double val : grades) s += val;
        return s / grades.length;
    }

    public boolean isTop() {
        return gpa() >= 3.5;
    }

    public int getId() {
        return id;
    }

    public void show() {
        System.out.printf("ID: %d | %-12s | GPA: %.2f | Top: %b\n", id, fName + " " + lName, gpa(), isTop());
    }
}
