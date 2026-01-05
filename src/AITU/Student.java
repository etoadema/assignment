package AITU;

public class Student {
    private int id;
    private String firstname, lastname;
    private double[] grades = new double[0];
    public static int nextId = 250001;
    public static String domain = "astanait.edu.kz";

    public Student(String fn, String ln) {
        this.id = nextId++;
        this.firstname = fn;
        this.lastname = ln;
    }

    public void addGrade(double g) {
        double[] t = new double[grades.length + 1];
        System.arraycopy(grades, 0, t, 0, grades.length);
        t[grades.length] = g;
        grades = t;
    }

    public double getGpa() {
        if (grades.length == 0) return 0;
        double s = 0;
        for (double v : grades) s += v;
        return s / grades.length;
    }

    public boolean isHonors() {
        return getGpa() >= 3.5;
    }

    public String getFullName() {
        return firstname + " " + lastname;
    }

    public String getEmail() {
        return id + "@" + domain;
    }

    public int getId() {
        return id;
    }
}
