package JavaTest;

import javax.sound.midi.Soundbank;

public class exceptions {
    static int f() {
        int x = 1;
        try{
            x = 2;
            return x;
        }
        finally{
            x = 4;
            System.out.println(x);
        }
    }
    static void main() {
        try {
            int[] arr = new int[6];
            arr[199] = 9;
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("final block");
        }

    }
}
