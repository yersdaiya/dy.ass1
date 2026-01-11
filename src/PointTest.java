import geometry.Point;







void main() {
    Point p1 = new Point();
    Point p2 = new Point(3, 4);

    IO.println(p1.distance(p2));
    IO.println(p2.distance(0, 0));
}
