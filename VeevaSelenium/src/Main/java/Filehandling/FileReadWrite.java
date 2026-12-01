package Filehandling;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReadWrite {
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("file-read-write-", ".txt");
        try {
            Files.writeString(file, "Hello, file handling!", StandardCharsets.UTF_8);
            System.out.println(Files.readString(file, StandardCharsets.UTF_8));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
