package ExceptionHandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ThrowsPractice {
    public static void main(String[] args) throws IOException {
        File file = new File("hello.txt");
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
    }
}
