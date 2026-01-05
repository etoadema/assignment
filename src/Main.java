import AITU.Student;
import GEOMETRY.Circle;
import GEOMETRY.Point;
import GEOMETRY.Rectangle;

import java.util.Random;


public class Main {
    public static void main(String[] args) {
        System.out.println("1. POINT TEST");
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);
        System.out.println("Distance: " + p1.distance(p2)); // 5.0

        System.out.println("\n2. CIRCLE TEST");
        Circle c1 = new Circle(0, 0, 5);
        Circle c2 = new Circle(1, 1, 2);
        System.out.println("Area: " + String.format("%.2f", c1.getArea()));
        System.out.println("C1 contains point (1,1): " + c1.contains(1, 1));
        System.out.println("C1 contains C2: " + c1.contains(c2));

        System.out.println("\n3. RECTANGLE TEST ===");
        Rectangle r1 = new Rectangle(0, 0, 10, 10);
        Rectangle r2 = new Rectangle(8, 8, 5, 5);
        System.out.println("R1 Perimeter: " + r1.getPerimeter());
        System.out.println("R1 overlaps R2: " + r1.overlaps(r2));

        System.out.println("\n4. TRIANGLE TEST");
        GEOMETRY.Triangle t1 = new GEOMETRY.Triangle(new Point(0,0), new Point(4,0), new Point(0,4));
        System.out.println("Triangle Area: " + t1.getArea());
        System.out.println("Contains point (1,1): " + t1.contains(new Point(1,1)));

        System.out.println("\n5. STUDENT & GROUP TEST");
        AITU.Group g = new AITU.Group("SE-2401");
        Random rnd = new Random();
        String[] names = {"Madi", "Alua", "Damir", "Zere", "Ilyas"};

        for (String n : names) {
            Student s = new Student(n, "AITU");
            for (int i = 0; i < 5; i++) s.addGrade(2.5 + rnd.nextDouble() * 1.5);
            g.addStudent(s);
            System.out.println(s.getId() + " " + s.getFullName() + " | GPA: " + String.format("%.2f", s.getGpa()));
        }

        System.out.println("\n" + g.toString());
        g.printHallOfFame();

        System.out.println("\nRemoving student 250002..");
        g.removeStudent(250002);
        System.out.println(g.toString());
    }
}