package geometry;

public class Circle {
    private double x, y, radius;

    public Circle() {
        this(0, 0, 1);
    }

    public Circle(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRadius() { return radius; }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public boolean contains(double x, double y) {
        return Math.sqrt(Math.pow(this.x - x, 2) + Math.pow(this.y - y, 2)) <= radius;
    }

    public boolean contains(Circle c) {
        double d = Math.sqrt(Math.pow(x - c.x, 2) + Math.pow(y - c.y, 2));
        return d + c.radius <= radius;
    }

    public boolean overlaps(Circle c) {
        double d = Math.sqrt(Math.pow(x - c.x, 2) + Math.pow(y - c.y, 2));
        return d < radius + c.radius;
    }
}
