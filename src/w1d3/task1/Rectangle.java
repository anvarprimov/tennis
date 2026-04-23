package w1d3.task1;

public class Rectangle extends Shape{
    Rectangle(int a, int b) {
        super(a, b);
    }

    @Override
    public void printArea() {
        System.out.println("Rectangle Area: " + (a * b));
    }
}
