package w1d3.task1;

public class Circle extends Shape{
    Circle(int a) {
        super(a, 0);
    }

    @Override
    public void printArea() {
        System.out.println("Circle Area: " + Math.round(Math.PI * a * a * 100) / 100.0);
    }
}
