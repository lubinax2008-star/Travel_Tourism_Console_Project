package models;

import java.util.*;
import java.time.*;
import java.time.format.*;
import utils.*;
import static utils.ConsoleColors.*;

public class Payment {
    String paymentId, bookingId, customerId, mode, status;
    double amount;

    public Payment(String paymentId, String bookingId, String customerId, double amount, String mode, String status) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.amount = amount;
        this.mode = mode;
        this.status = status;
    }

    public void saveToFile() {
        try {
            String data = paymentId + "," + bookingId + "," + customerId + "," + amount + "," + mode + "," + status;
            FileHandler.write("data/payments.txt", data);
            System.out.println(GREEN_BOLD + "Payment saved successfully!" + RESET);
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error saving payment: " + e.getMessage() + RESET);
        }
    }

    public static void showCustomerPayments(String customerId) {
        try {
            System.out.println(CYAN_BOLD + "\n===============================" + RESET);
            System.out.println(BLUE_BOLD + "         PAYMENT RECEIPT       " + RESET);
            System.out.println(CYAN_BOLD + "===============================" + RESET);

            List<String> lines = FileHandler.read("data/payments.txt");
            boolean found = false;

            for (String l : lines) {
                String[] p = l.split(",");
                if (p.length >= 6 && p[2].equals(customerId)) {
                    found = true;
                    System.out.println(CYAN_BOLD + "Payment ID   :" + RESET + " " + p[0]);
                    System.out.println(CYAN_BOLD + "Booking ID   :" + RESET + " " + p[1]);
                    System.out.println(CYAN_BOLD + "Amount Paid  :" + RESET + " ₹" + p[3]);
                    System.out.println(CYAN_BOLD + "Mode         :" + RESET + " " + p[4]);
                    System.out.println(CYAN_BOLD + "Status       :" + RESET + " " + p[5]);
                    System.out.println(GREEN + "-----------------------------------" + RESET);
                }
            }

            if (!found) {
                System.out.println(YELLOW_BOLD + "No payments found for this customer!" + RESET);
            }

        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error showing payments: " + e.getMessage() + RESET);
        }
    }
}
