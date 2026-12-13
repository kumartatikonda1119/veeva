package FileHandling;

import java.io.File;

public class FilePermissionsPractice {
    public static void main(String[] args) {
        File file = new File("src/main/java/FileHandling/hello.txt");
        System.out.println(file.canRead());
        System.out.println(file.canWrite());
        System.out.println(file.canExecute());
        file.setReadOnly();
        System.out.println(file.canWrite());
        file.setWritable(true);
        System.out.println(file.canWrite());
    }
}
