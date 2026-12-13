package FileHandling;

import java.io.File;
import java.io.IOException;

public class FilesPractice {
    public static void main(String[] args) {
        try{
            File file = new File("./src/main/java/FileHandling/hello.txt");
            if(file.createNewFile()){
                System.out.println("new file has been created");
            }
            else {

                System.out.println("already exitst " + file.getName());
            }
            file.delete();
        }
        catch(IOException e) {
            e.printStackTrace();
        }
    }
}
