package w1d3.task1;

public class ShapeTester {
    public static void main(String[] args) {
        Shape r = new Rectangle(4, 5);
        Shape t = new Triangle(4, 5);
        Shape c = new Circle(3);

        r.printArea();
        t.printArea();
        c.printArea();
    }
}
