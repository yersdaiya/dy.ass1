import geometry.Rectangle;

void main() {
    Rectangle r1 = new Rectangle();
    Rectangle r2 = new Rectangle(0, 0, 0.5, 0.5);

    IO.println(r1.contains(0, 0));
    IO.println(r1.contains(r2));
    IO.println(r1.overlaps(r2));
}
