package Jan30;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Student conde = new Student("Heron", 68); // default
        Student aguilar = new Student("Daniel");
        Student sario = new Student("Sarah");
        System.out.println(conde.toString());
        Student.printCount();
        Scanner sc = new Scanner(System.in);
        int hi = sc.nextInt(2);
        System.out.println(hi);
        System.out.println(Math.PI);
    }
}
