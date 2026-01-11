import geometry.Point;
import geometry.Triangle;

void main() {
    Triangle t = new Triangle();
    Point p = new Point(1, 2);

    IO.println(t.getArea());
    IO.println(t.contains(p));
}

