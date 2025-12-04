package ua.carrental;

import java.time.LocalDate;

public class Rental {
    protected Car car;
    protected Customer customer;
    protected LocalDate startDate;
    protected LocalDate endDate;

    public Rental(Car car, Customer customer, LocalDate startDate, LocalDate endDate) {
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Rental: " + car + " -> " + customer + " from " + startDate + " to " + endDate;
    }
}
