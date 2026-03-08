package Feb27;

public class NamedRunnable implements Runnable {
    private String name;

    public NamedRunnable(String name) {
        this.name = name;
    }

    @Override
    public void run() {
//        while (true);
        System.out.println("Hello, " + name);
    }
}
