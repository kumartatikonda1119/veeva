package ExceptionHandling;

public class ThrowPractice {
    public static void main(String[] args) {
        int x = 10;
        if(x < 11) throw new IllegalArgumentException("under age");
    }
}
