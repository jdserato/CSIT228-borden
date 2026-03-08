package Feb06;

public abstract class Animal {
    private final String name;
    private int age;

    public Animal(String name, int age) throws NegativeAgeException{ // propagator
        this.name = name;
        setAge(age);
    }

    public void birthday() {
        int oldAge = age;

        // in the middle
        System.out.println("Happy birthday, " + name);
        age--;

        assert age > oldAge : "You cannot go younger";
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws NegativeAgeException {
        if (age < 0) {
            throw new NegativeAgeException(age);
        } else {
            this.age = age;
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + name + " (" + age + ")";
    }
}
