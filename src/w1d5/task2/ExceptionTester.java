package w1d5.task2;

public class ExceptionTester {
    public static void main(String[] args) {
        int a = 7;
        int b = 2;
        try {
            if (a % b != 0) {
                throw new NonIntResultException(a, b);
            }
            System.out.println(a / b);
        } catch (NonIntResultException e) {
            System.out.println(e.getMessage());
        }
        a = 8;

        try {
            if (a % b != 0) {
                throw new NonIntResultException(a, b);
            }
            System.out.println(a / b);
        } catch (NonIntResultException e) {
            System.out.println(e.getMessage());
        }
    }
}
