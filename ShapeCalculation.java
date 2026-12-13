interface Drawable {
    void draw();
}

abstract class Shape {
    public abstract double calculateArea();

    public void display() {
        System.out.println("Area: " + calculateArea());
    }
}

class Circle extends Shape implements Drawable {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle with radius " + radius);
    }
}

class Rectangle extends Shape implements Drawable {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle (" + length + " x " + width + ")");
    }
}

public class ShapeCalculation {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        circle.draw();
        circle.display();

        System.out.println();

        Rectangle rectangle = new Rectangle(4.0, 6.0);
        rectangle.draw();
        rectangle.display();
    }
}
