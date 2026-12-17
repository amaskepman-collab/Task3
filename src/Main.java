import java.util.Scanner; //надо

public class Main {
    public static final Line L1 =
            new Line(0, 7, -4);

    public static final VerticalParabola P1 =
            new VerticalParabola(3, 1, 1);

    public static final HorizontalParabola P2 =
            new HorizontalParabola(2, 3, 0.5);

    public static final HorizontalParabola P3 =
            new HorizontalParabola(-4, -2, 0.5);

    public static final Circle C1 =
            new Circle(-2, -4, 5);

    public static SimpleColor getColor(double x, double y) {
        boolean l = L1.isPointAboveLine(x, y);
        boolean p1 = P1.isPointAboveParabola(x, y);
        boolean p2 = P2.isPointRightOfParabola(x, y);
        boolean p3 = P3.isPointRightOfParabola(x, y);
        boolean c = C1.isPointInsideCircle(x, y);

        if (!l) {
            if (p3 && c) {
                return SimpleColor.BLUE;
            }

            if (p3) {
                return SimpleColor.GRAY;
            }

            return SimpleColor.YELLOW;
        }

        if (p1) {
            if (p2 || p3) {
                return SimpleColor.BLUE;
            }

            return SimpleColor.ORANGE;
        }

        if (p3) {
            if (c) {
                return SimpleColor.YELLOW;
            }

            return SimpleColor.ORANGE;
        }

        if (y < -2) {
            return SimpleColor.GREEN;
        }

        if (x < 3) {
            return SimpleColor.BLUE;
        }

        return SimpleColor.YELLOW;
    }

    public static void printColorForPoint(double x, double y) {
        System.out.println("(" + x + ", " + y + ") -> "
                + getColor(x, y));
    }

    public static void main(String[] args) {
        printColorForPoint(-8, 5);
        printColorForPoint(-5, -4);
        printColorForPoint(-2, -2);
        printColorForPoint(1, 0.5);
        printColorForPoint(3, 8);
        printColorForPoint(3, 3);
        printColorForPoint(0, 8);
        printColorForPoint(3, 1.1);
        printColorForPoint(8, 0);
        printColorForPoint(8, 3);
        printColorForPoint(2.8, -3);
        printColorForPoint(8, 6);
        printColorForPoint(8, 9);
        printColorForPoint(8, -9);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Input X: ");
        double x = scanner.nextDouble();

        System.out.print("Input Y: ");
        double y = scanner.nextDouble();

        if (x >= -10 && x <= 10 && y >= -10 && y <= 10) {
            printColorForPoint(x, y);
        } else {
            System.out.println("Invalid coordinates");
        }
    }
}