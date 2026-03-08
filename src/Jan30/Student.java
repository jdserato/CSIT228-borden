package Jan30;

public class Student {
    public String name;
    int age;
    static int count;

    public Student(String name) {
        this(name, 18);
    }

    public Student(String name, int age) {
//        this.name = name;
//        this.age = age;
//        count++;
    }

    public static void printCount() {
        System.out.println("Total number of students: " + count);
    }
//
//    @Override
//    public String toString() {
//        return name.charAt(0) + "";
//    }
}
