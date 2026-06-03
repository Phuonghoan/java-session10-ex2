abstract class Shape {
    // Phương thức area trả về 0 mặc định
    public abstract double area();
}

class Rectangle extends Shape {
    private double width;
    private double height;

    // Constructor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Override area()
    @Override
    public double area() {
        return width * height;
    }
}

class Circle extends Shape {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Override area()
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

public class main {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(2, 3);
        Shape s2 = new Circle(1);

        System.out.println("Area of Rectangle: " + s1.area());
        System.out.println("Area of Circle: " + s2.area());
    }
}