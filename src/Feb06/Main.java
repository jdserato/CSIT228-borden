package Feb06;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) { // catcher
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        try {
            Animal a = new Cat("Jay", sc.nextInt());
            System.out.println(a);
            a.birthday();
            System.out.println(a);
            return;
        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
        } catch (NegativeAgeException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Thank you for using the software.");
        }
        System.out.println("END");
    }

}
