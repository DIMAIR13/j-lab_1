package ua.carrental;

import java.time.LocalDate;

public class Payment {
    private Rental rental;
    private double amount;
    private LocalDate paymentDate;

    public Payment(Rental rental, double amount, LocalDate paymentDate) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        this.rental = rental;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    @Override
    public String toString() {
        return "Payment: " + amount + " on " + paymentDate + " for " + rental;
    }
}
