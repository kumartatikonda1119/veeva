package com.veeva.payments;

import java.util.ArrayList;
import java.util.List;

interface Refundable {
    double refund();
}
abstract class Payment{
    private double amount;
    private String paymentId;
    Payment(double amount, String paymentId) {
        if(amount <= 0) throw new IllegalArgumentException("amount >= 0");
        this.amount = amount;
        this.paymentId = paymentId;
    }
    abstract double calculateFee();
    abstract String recipt();
    double getAmount() {
        return amount;
    }
    String getPaymentId() {
        return paymentId;
    }

}
class CreditCardPayment extends Payment implements Refundable{


    CreditCardPayment(double amount, String paymentId) {
        super(amount, paymentId);
    }
    @Override
    double calculateFee() {
        return (getAmount() * 0.2);
    }

    @Override
    String recipt() {
        return "id : " + getPaymentId() + " amount is : " + Double.toString(getAmount()) + " fee is : " + Double.toString(calculateFee());
    }

    @Override
    public double refund() {
        return getAmount();
    }
}
class UpiPayment extends Payment implements Refundable{

    UpiPayment(double amount, String paymentId) {
        super(amount, paymentId);
    }
    @Override
    double calculateFee() {
        return (getAmount());
    }

    @Override
    String recipt() {
        return "id : " + getPaymentId() + " amount is : " + Double.toString(getAmount()) + " fee is : " + Double.toString(calculateFee());
    }

    @Override
    public double refund() {
        return getAmount();
    }
}
class WalletPayment extends Payment {

    WalletPayment(double amount, String paymentId) {
        super(amount, paymentId);
    }
    @Override
    double calculateFee() {
        return 5.0;
    }

    @Override
    String recipt() {
        return "id : " + getPaymentId() + " amount is : " + Double.toString(getAmount()) + " fee is : " + Double.toString(calculateFee());
    }
}
public class PaymentSystem {
    static void main() {
        Payment creditCardPayment = new CreditCardPayment(330,"1423asd");
        Payment upiPayment = new UpiPayment(3330,"1423a33sd");
        Payment walletPayment = new WalletPayment(3330,"142321233asd");
        List<Payment> payments = new ArrayList<>();
        payments.add(creditCardPayment);
        payments.add(upiPayment);
        payments.add(walletPayment);
        for(Payment i: payments) {
            System.out.println(i.recipt());
        }
    }
}
