package ua.carrental;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            Car car1 = Car.of("AA1234BB", "Toyota Corolla", 2020, 45000);
            Customer customer1 = new Customer("Ivan", "Petrenko", "DL123456", LocalDate.of(1995, 5, 15));
            Rental rental1 = new Rental(car1, customer1, LocalDate.now(), LocalDate.now().plusDays(5));
            Payment payment1 = new Payment(rental1, 3500.0, LocalDate.now());
            Branch branch = new Branch("Downtown", "Kyiv");

            System.out.println(branch);
            System.out.println(car1);
            System.out.println(customer1);
            System.out.println(rental1);
            System.out.println(payment1);

            // Викличемо помилку валідації
            System.out.println("\n--- Invalid example ---");
            Car broken = new Car("", "BMW", 2026, -10); // згенерує виняток

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
