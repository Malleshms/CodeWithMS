record Point(int x, int y) {}

public class RecordPatternDemo {
    public static void main(String[] args) {
        Object obj = new Point(10, 20);

        // Old way
        if (obj instanceof Point p) {
            System.out.println("Point: " + p.x() + ", " + p.y());
        }

        // Java 21 Record Pattern matching (destructuring)
        if (obj instanceof Point(int x, int y)) {
            System.out.println("Destructured: x=" + x + ", y=" + y);
        }
    }
}
