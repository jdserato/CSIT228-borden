package Feb27;

import Feb10.CompositeRunnable;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static int maincount = 0;

    public static void main(String[] args) {
        List<Thread> threads = new ArrayList<>();
        int max = 500_000;
        int thr = 100;
        int prev = 2;
        int div = max / thr;
        for (int i = 1; i <= thr; i++) {
            threads.add(new Thread(
                    new CompositeRunnable(prev, i == thr ? max : div * i)));
            prev = div * i + 1;
        }
//        System.out.println(threads.getFirst().isAlive());
//        System.out.println(threads.getFirst().getState());
        for (Thread t : threads) {
            t.start();
        }
//        System.out.println(threads.getFirst().isAlive());
//        System.out.println(threads.getFirst().getState());
//        System.out.println("MANA si MAIN");
        long start = System.currentTimeMillis();
        int i = 0;
        for (Thread t : threads) {
            try {
                t.join();
//                System.out.println(i+++" dies");
            } catch (InterruptedException e) {
            }
        }
//        System.out.println(threads.getFirst().isAlive());
        long end = System.currentTimeMillis();
        System.out.println("MAIN TIME = " + (end-start));
        System.out.println("MAIN COUNT = " + CompositeRunnable.count);
//        System.out.println("MAIN DIES");
    }
}
