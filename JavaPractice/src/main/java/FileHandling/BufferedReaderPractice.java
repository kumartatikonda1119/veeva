package FileHandling;

import java.io.*;

public class BufferedReaderPractice {
    public static void main(String[] args) {
        File file = new File("src/main/java/FileHandling/hello.txt");
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }
}
