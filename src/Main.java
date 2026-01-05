import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST 1: GEOMETRY ===");

        // Тест Круга
        CustomCircle c1 = new CustomCircle(0, 0, 10);
        CustomCircle c2 = new CustomCircle(2, 2, 3);
        System.out.println("Circle1 contains Circle2: " + c1.contains(c2));
        System.out.println("Point (11,0) in Circle1: " + c1.hasPoint(11, 0));

        // Тест Прямоугольника
        Box b1 = new Box(0, 0, 10, 10);
        Box b2 = new Box(8, 0, 5, 5);
        System.out.println("Box1 overlaps Box2: " + b1.overlaps(b2));

        // Тест Треугольника
        Trigo t = new Trigo(new aitu_task.Vec2(0, 0), new aitu_task.Vec2(5, 0), new aitu_task.Vec2(0, 5));
        System.out.println("Area of Triangle: " + t.area());
        System.out.println("Point (1,1) in Triangle: " + t.hasPoint(new aitu_task.Vec2(1, 1)));

        System.out.println("\n=== TEST 2: STUDENTS ===");
        UniGroup group = new UniGroup();
        Random r = new Random();

        Scholar s1 = new Scholar("Madi", "Aitu");
        Scholar s2 = new Scholar("Alua", "Se");
        Scholar s3 = new Scholar("Ilyas", "It");

        Scholar[] ss = {s1, s2, s3};
        for (Scholar s : ss) {
            for (int i = 0; i < 3; i++) s.pushGrade(3.0 + r.nextDouble());
            group.add(s);
        }

        System.out.println("Initial list:");
        group.listAll();

        System.out.println("\nRemoving student with ID 250002...");
        group.remove(250002);

        System.out.println("Updated list:");
        group.listAll();
    }
}