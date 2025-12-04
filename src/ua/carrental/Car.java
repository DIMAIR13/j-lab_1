package ua.carrental;

import ua.util.Utils;
import java.util.Objects;

public class Car {
    private String licensePlate;
    private String model;
    private int year;
    private double mileage;

    public Car(String licensePlate, String model, int year, double mileage) {
        setLicensePlate(licensePlate);
        setModel(model);
        setYear(year);
        setMileage(mileage);
    }

    // Factory method
    public static Car of(String plate, String model, int year, double mileage) {
        return new Car(plate, model, year, mileage);
    }

    public String getLicensePlate() { return licensePlate; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getMileage() { return mileage; }

    public void setLicensePlate(String licensePlate) {
        if (!Utils.validateString(licensePlate)) throw new IllegalArgumentException("Invalid plate");
        this.licensePlate = licensePlate;
    }

    public void setModel(String model) {
        if (!Utils.validateString(model)) throw new IllegalArgumentException("Invalid model");
        this.model = model;
    }

    public void setYear(int year) {
        if (!Utils.validateYear(year)) throw new IllegalArgumentException("Invalid year");
        this.year = year;
    }

    public void setMileage(double mileage) {
        if (!Utils.validatePositive(mileage)) throw new IllegalArgumentException("Invalid mileage");
        this.mileage = mileage;
    }

    @Override
    public String toString() {
        return model + " (" + licensePlate + ", " + year + ", " + mileage + " km)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        Car car = (Car) o;
        return licensePlate.equals(car.licensePlate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(licensePlate);
    }
}
