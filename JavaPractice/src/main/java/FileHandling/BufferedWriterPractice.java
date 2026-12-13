package FileHandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterPractice {
    public static void main(String[] args) {
        File file = new File("./src/main/java/FileHandling/hello.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("Hello, how are you?");
            writer.newLine();
            writer.write("I am studying Java");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
