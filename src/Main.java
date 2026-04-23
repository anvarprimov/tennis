import java.util.ArrayList;
import java.util.List;

public class Main {
    static int counter = 0;
    public static void main(String[] args) throws MyException, InterruptedException {

        Thread t1 = new Thread(() ->
        {
            for (int i = 0; i < 10000; i++) {
                increment();
            }
        });
        Thread t2 = new Thread(() ->
        {
            for (int i = 0; i < 10000; i++) {
                increment();
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println(counter);
    }

    private static synchronized void increment() {
        counter++;
    }
}