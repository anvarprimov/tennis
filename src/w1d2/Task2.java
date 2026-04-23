package w1d2;

public class Task2 {
    public static void main(String[] args) {
        MyInteger a = new MyInteger(1);
        MyInteger b = new MyInteger(1);
        MyInteger c = new MyInteger(2);
        MyInteger d = a;
        Integer e = 1;

        System.out.println(a.equals(b));
        System.out.println(a.equals(c));
        System.out.println(a.equals(d));
        System.out.println(a.equals(e));
    }
}
