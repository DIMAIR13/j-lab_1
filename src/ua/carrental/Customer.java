package ua.carrental;

import java.time.LocalDate;

public class Customer {
    private String firstName;
    private String lastName;
    private String driverLicense;
    private LocalDate birthDate;

    public Customer(String firstName, String lastName, String driverLicense, LocalDate birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.driverLicense = driverLicense;
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + driverLicense + ")";
    }
}
