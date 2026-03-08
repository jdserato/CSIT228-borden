package Feb06;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Sample {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("meow.txt"));
        } catch (FileNotFoundException e) {
            System.out.println("File does not exist.");
        }
    }
}
