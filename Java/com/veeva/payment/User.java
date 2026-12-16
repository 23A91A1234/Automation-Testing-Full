package com.veeva.payment;

import java.util.ArrayList;
import java.util.List;

interface Refundable {
    double refund();
}

abstract class Payment {
    private int paymentId;
    private double amount;

    public Payment(int paymentId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.paymentId = paymentId;
        this.amount = amount;
    }

    protected double getAmount() {
        return amount;
    }

    public abstract double calculateFee();

    public String receipt() {
        return "Id: " + paymentId + "\nAmount: " + amount + "\nFee: " + calculateFee() + "\nTotal: " + (amount + calculateFee());
    }
}

class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(int paymentId, double amount) {
        super(paymentId, amount);
    }

    @Override
    public double calculateFee() {
        return 0.02 * getAmount();
    }

    @Override
    public double refund() {
        return getAmount();
    }
}

class UpiPayment extends Payment implements Refundable {
    public UpiPayment(int paymentId, double amount) {
        super(paymentId, amount);
    }

    @Override
    public double calculateFee() {
        return 0;
    }

    @Override
    public double refund() {
        return getAmount();
    }
}

class WalletPayment extends Payment {
    public WalletPayment(int paymentId, double amount) {
        super(paymentId, amount);
    }

    @Override
    public double calculateFee() {
        return 5;
    }
}

public class User {
    public static void main(String[] args) {
        List<Payment> methods = new ArrayList<>();
        methods.add(new CreditCardPayment(1, 100.00));
        methods.add(new UpiPayment(2, 75.00));
        methods.add(new WalletPayment(3, 50.00));

        for (Payment method : methods) {
            System.out.println(method.receipt());
            System.out.println("\n------------------------------------------------------------\n");
        }
    }
}
