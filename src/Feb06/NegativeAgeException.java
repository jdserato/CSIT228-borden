package Feb06;

public class NegativeAgeException extends Exception{
    public NegativeAgeException(int age) {
        super("Age entered, " + age + ", cannot be negative");
    }
}
