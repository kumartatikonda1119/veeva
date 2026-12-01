class InsufficientFundsException extends Exception{
    InsufficientFundsException(String s) {
        super(s);
    }
}
public class  BankAccount {
    String name;
    double balance;
    BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
    void deposit(double amount) throws Exception {
        if(amount < 0) {
            throw new Exception("amount must be positive");
        }
        balance += amount;
    }
    void withdraw(double amount) throws Exception, Exception {
        if(amount > balance) {
            throw new InsufficientFundsException("insufficient Balance");
        }
        if(amount < 0) {
            throw new Exception("amount must be positive");
        }
        balance -= amount;
    }
    double getBalance() {
        return balance;
    }
    public static void main(String[] args) {


        BankAccount b = new BankAccount("kumar", 1000);
        b.getBalance();
        try {
            b.withdraw(100000);
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        // try {
        //     System.out.println(1/0);
        // }
        // catch (Exception e) {
        //     System.out.println( e.getMessage());
        // }
        // System.out.println("kumar is a good boy");
    }
}
