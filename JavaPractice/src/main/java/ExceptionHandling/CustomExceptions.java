package ExceptionHandling;
class InsufficientFundsException extends Exception{
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}
class BankAccount{
    private double balance;
    private String accountNo;
    BankAccount(double balance, String accountNo) {
        this.balance = balance;
        this.accountNo = accountNo;
    }
    double getBalance() {
        return balance;
    }
    void addBalance(double amount) {
        if(amount < 0) throw new UnsupportedOperationException("No negatives");
        balance += amount;
    }
    void withdraw(double amount) throws InsufficientFundsException {
        if(amount < 0) throw new UnsupportedOperationException("no negatives");
        if(amount > balance) throw new InsufficientFundsException("low balance");
        balance -= amount;
    }
}
public class CustomExceptions {
    public static void main(String[] args) throws InsufficientFundsException {
        BankAccount acc = new BankAccount(1000.0, "12445533");
        acc.addBalance(2);
        acc.withdraw(122222);
    }
}
