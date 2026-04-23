package w1d3.task1;

public class Triangle extends Shape{
    Triangle(int a, int b) {
        super(a, b);
    }

    @Override
    public void printArea() {
        System.out.println("Triangle Area: " + (0.5 * a * b));
    }
}
