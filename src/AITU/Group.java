package AITU;

public class Group {
    private String title;
    private Student[] students = new Student[4];
    private int numberOfStudents = 0;

    public Group(String title) { this.title = title; }
    public void addStudent(Student s) {
        if (numberOfStudents == students.length) {
            Student[] t = new Student[students.length * 2];
            System.arraycopy(students, 0, t, 0, students.length);
            students = t;
        }
        students[numberOfStudents++] = s;
    }
    public boolean removeStudent(int id) {
        for (int i = 0; i < numberOfStudents; i++) {
            if (students[i].getId() == id) {
                for (int j = i; j < numberOfStudents - 1; j++) students[j] = students[j+1];
                students[--numberOfStudents] = null;
                return true;
            }
        }
        return false;
    }
    public void printHallOfFame() {
        System.out.println("--- Honors Students ---");
        for (int i = 0; i < numberOfStudents; i++)
            if (students[i].isHonors()) System.out.println(students[i].getFullName() + " (GPA: " + String.format("%.2f", students[i].getGpa()) + ")");
    }
    public double getAverageGpa() {
        double s = 0; for (int i = 0; i < numberOfStudents; i++) s += students[i].getGpa();
        return numberOfStudents == 0 ? 0 : s / numberOfStudents;
    }
    public String toString() {
        return "Group: " + title + " | Count: " + numberOfStudents + " | Avg GPA: " + String.format("%.2f", getAverageGpa()); }
}