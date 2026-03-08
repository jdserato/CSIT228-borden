package Feb10;

public interface MyList<T> {
    void insert(T num);
    int remove(T num);
    T get(int index);
    int size();
    void print();
}
