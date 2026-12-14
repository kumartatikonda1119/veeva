package JavaTest;

class InsufficientBlanceException extends Exception {
    public InsufficientBlanceException(String msg) {
        super(msg);
    }
}

class Account {
    private String accNo;
    private double balance;

    Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    public void withdraw(int amount) throws InsufficientBlanceException {
        if (amount < 0) throw new IllegalArgumentException("no negatives allowed");
        if (amount > balance) throw new InsufficientBlanceException("low balance");
        balance -= amount;
    }
}

public class CustomException {
    static void main() {

        Account acc = new Account("1329140293", 21);
        try {
            acc.withdraw(1);
            acc.withdraw(232);

        }
        catch (InsufficientBlanceException e) {
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("finally block");
        }
    }
}

