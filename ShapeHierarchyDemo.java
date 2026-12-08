import java.util.Arrays;
import java.util.Comparator;

abstract class Shape {
    protected String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    abstract double perimeter();

   
    int compareArea(Shape other) {
        return Double.compare(this.area(), other.area());
    }

    
    int compareArea(double targetArea) {
        return Double.compare(this.area(), targetArea);
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    
    Circle(double value, boolean isDiameter) {
        super("Circle");
        this.radius = isDiameter ? value / 2.0 : value;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

   
    Rectangle(double side) {
        this(side, side);
        this.name = "Square(Rectangle)";
    }

    @Override
    double area() {
        return width * height;
    }

    @Override
    double perimeter() {
        return 2 * (width + height);
    }
}

class Triangle extends Shape {
    private double a, b, c;

    Triangle(double a, double b, double c) {
        super("Triangle");
        this.a = a;
        this.b = b;
        this.c = c;
    }

  
    Triangle(double side) {
        this(side, side, side);
        this.name = "EquilateralTriangle";
    }

    @Override
    double area() {
        double s = (a + b + c) / 2.0;
        return Math.sqrt(Math.max(0.0, s * (s - a) * (s - b) * (s - c)));
    }

    @Override
    double perimeter() {
        return a + b + c;
    }
}

public class ShapeHierarchyDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(3.0),
            new Circle(10.0, true), // diameter 10 -> radius 5
            new Rectangle(4.0, 6.0),
            new Rectangle(5.0),
            new Triangle(6.0, 8.0, 10.0)
        };

  
        Arrays.sort(shapes, Comparator.comparingDouble(Shape::area).reversed());

        System.out.println("Shapes sorted by area (descending):");
        for (Shape s : shapes) {
            System.out.printf("%-22s | Area: %7.2f | Perimeter: %7.2f%n",
                    s.name, s.area(), s.perimeter());
        }

        System.out.println("\nComparison with 50.0 area: " + shapes[0].compareArea(50.0));
        System.out.println("Comparison between largest and smallest: " + shapes[0].compareArea(shapes[shapes.length - 1]));
    }
}
