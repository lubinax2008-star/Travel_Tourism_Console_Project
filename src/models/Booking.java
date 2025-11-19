package models;

import java.util.*;
import utils.*;
import static utils.ConsoleColors.*;

public class Booking {
    String bookingId, packageId, customerId, startDate, travelMode, status, guideId;
    int travelers;
    double totalAmount;

    public Booking(String bookingId, String packageId, String customerId, String startDate,
                   int travelers, String travelMode, double totalAmount, String status) {

        this.bookingId = bookingId;
        this.packageId = packageId;
        this.customerId = customerId;
        this.startDate = startDate;
        this.travelers = travelers;
        this.travelMode = travelMode;
        this.totalAmount = totalAmount;
        this.status = status;
        this.guideId = "None";  
    }

    public void saveToFile() {
        try {
            String data = bookingId + "," + packageId + "," + customerId + "," + startDate + "," +
                          travelers + "," + travelMode + "," + totalAmount + "," + status + "," +
                          guideId;

            FileHandler.write("data/bookings.txt", data);  
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error saving booking: " + e.getMessage() + RESET);
        }
    }

    public static void showCustomerBookings(String customerId) {
        try {
            List<String> lines = FileHandler.read("data/bookings.txt");
            boolean found = false;

            for (String l : lines) {
                String[] b = l.split(",");

                if (b.length >= 9 && b[2].equals(customerId)) {
                    found = true;

                    System.out.println(CYAN_BOLD + "Booking ID   : " + b[0]);
                    System.out.println("Package ID   : " + b[1]);
                    System.out.println("Start Date   : " + b[3]);
                    System.out.println("Travelers    : " + b[4]);
                    System.out.println("Travel Mode  : " + b[5]);
                    System.out.println("Total Amount : ₹" + b[6]);
                    System.out.println("Status       : " + b[7]);
                    System.out.println("Guide        : " + b[8]);
                    System.out.println("-----------------------------------" + RESET);
                }
            }

            if (!found) {
                System.out.println(RED_BOLD + "No bookings found for your account." + RESET);
            }

        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error showing bookings: " + e.getMessage() + RESET);
        }
    }
}