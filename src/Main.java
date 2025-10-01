public class Main {
    public static void main (String[] args)

    {
        System.out.println("Моделирование геометрических фигур:\n");

        System.out.println("1. Тестирование кругов:");
        System.out.println("----------------------------");

        Circle circle1 = new Circle();
        System.out.println("Круг 1 (по умолчанию): ");
        System.out.println(circle1);
        System.out.println();

        Circle circle2 = new Circle(5.0, "red", true );
        System.out.println(" Круг 2(радиус 5, цвет красный, заливка true): ");

        System.out.println("2. Тестирование примоугольников: ");
        System.out.println("----------------------------");

        Rectangle rectangle1 = new Rectangle();
    }
}

