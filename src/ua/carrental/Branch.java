package ua.carrental;

public class Branch {
    private String name;
    private String location;

    public Branch(String name, String location) {
        this.name = name;
        this.location = location;
    }

    @Override
    public String toString() {
        return "Branch: " + name + " (" + location + ")";
    }
}
