package ExceptionHandling;

import java.io.IOException;

public class ThrowAndThrows {
    public static void main(String[] args) throws IOException{
        int age = 12;
        if(age < 18) throw new IOException("not eligible to vote");
    }
}
