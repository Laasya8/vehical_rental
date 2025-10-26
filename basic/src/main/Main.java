package main;
import dao.*;
import model.Vehicle;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        VehicleDAO vehicleDAO = new VehicleDAO();
        CustomerDAO customerDAO = new CustomerDAO();
        BookingDAO bookingDAO = new BookingDAO();

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Vehicle Rental System");

        List<Vehicle> vehicles = vehicleDAO.getAvailableVehicles();
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }

        System.out.print("Enter vehicle ID to book: ");
        int vehicleId = sc.nextInt(); sc.nextLine();

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        int customerId = customerDAO.addCustomer(name, email, phone);

        System.out.print("Enter start date (YYYY-MM-DD): ");
        String start = sc.nextLine();
        System.out.print("Enter end date (YYYY-MM-DD): ");
        String end = sc.nextLine();

        boolean booked = bookingDAO.bookVehicle(customerId, vehicleId, start, end);
        System.out.println(booked ? "Booking successful!" : "Booking failed.");
        sc.close();
    }
}
