package Mar06;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankMain {
    public static void main(String[] args) {
        BankAccount vince = new BankAccount("Vince", 1000, new Scanner(System.in), new Scanner(System.in));
        List<Thread> threads = new ArrayList<>();
        threads.add(new Thread(new CostWorker(vince, "VECO", 600)));
        threads.add(new Thread(new CostWorker(vince, "MCWD", 300)));
        threads.add(new Thread(new DebitWorker(vince, "Salary", 500)));
        threads.add(new Thread(new CostWorker(vince, "Genshin", 280)));
        for (Thread t : threads) {
            t.start();
        }
        while (true) {
            threads.getLast().interrupt();
        }
//        System.out.println(vince.getBalance());
    }
}
