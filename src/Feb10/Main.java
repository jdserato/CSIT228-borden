package Feb10;

public class Main {
    public static void main(String[] args) {
        MyList<Integer> intList = new MyArrayList<>();
        MyList<String> strList = new MyArrayList<>();
        intList.insert(5);
        strList.insert("Vince");
        strList.insert("Serato");
    }

    private static <T> void display(T n) {
        System.out.println(n.getClass().getSimpleName() + " " + n);
    }
}
