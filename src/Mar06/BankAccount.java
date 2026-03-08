package Mar06;

import java.util.Scanner;

public class BankAccount {
    private String name;
    private double balance;
    private Scanner a;
    private Scanner b;

    public BankAccount(String name, double balance, Scanner a, Scanner b) {
        this.name = name;
        this.balance = balance;
        this.a = a;
        this.b = b;
    }

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public boolean withdraw(double amount) {
        synchronized (a) {
            System.out.println("SYNC A");
            try {
                Thread.sleep(1000);
                synchronized (b) {
                    System.out.println("YEY");
                }
            } catch (InterruptedException e) {

            }
        }
        System.out.println("WITHDRAW");
        synchronized (this) {
            if (balance >= amount) {
                try {
                    Thread.sleep(2_000);
                } catch (InterruptedException _) {
                    System.out.println("INTERRUPTED");
                }
                balance -= amount;
                return true;
            }
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        synchronized (b) {
            System.out.println("SYNC B");
            try {
                Thread.sleep(1000);
                synchronized (a) {
                    System.out.println("YEY");
                }
            } catch (InterruptedException e) {

            }
        }
        System.out.println("DEPOSITING");
        synchronized (this) {
            balance += amount;
        }
    }
}
