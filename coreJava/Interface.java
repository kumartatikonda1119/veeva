/**
 * InnerInterface
 */
 interface Payable {
    public double pay();
    default void printRecipt() {
        System.out.println("amount is paid");
    }
    
}
/**
 *  Teacher implements
 */
 class  Teacher implements Payable{
    double salary;
    public double pay() {
        return salary;
    }

    
}
public class Interface {
    public static void main(String[] args) {
        Payable t = new Teacher();
        t.printRecipt();
    }
}
