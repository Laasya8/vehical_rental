package model;

public class Vehicle {
    private int id;
    private String model;
    private String type;
    private double pricePerDay;
    private boolean available;

    public Vehicle(int id, String model, String type, double pricePerDay, boolean available) {
        this.id = id;
        this.model = model;
        this.type = type;
        this.pricePerDay = pricePerDay;
        this.available = available;
    }

    public String toString() {
        return id + " - " + model + " (" + type + ") - ₹" + pricePerDay + "/day - " + (available ? "Available" : "Booked");
    }

    public int getId() { return id; }
}
