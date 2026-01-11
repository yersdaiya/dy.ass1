import geometry.Circle;

void main() {
    Circle c1 = new Circle();
    Circle c2 = new Circle(1, 1, 0.5);

    IO.println(c1.getArea());
    IO.println(c1.contains(0.5, 0.5));
    IO.println(c1.contains(c2));
    IO.println(c1.overlaps(c2));
}
