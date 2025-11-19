package users;

import java.util.*;
import java.time.*;
import java.time.format.*;
import utils.*;
import models.*;
import static utils.ConsoleColors.*;

public class TravelAgent extends User {
    public TravelAgent(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════╗");
                System.out.println("║          " + YELLOW_BOLD + "TRAVEL AGENT MENU" + CYAN_BOLD + "           ║");
                System.out.println("╚══════════════════════════════════════╝" + RESET);

                System.out.println(YELLOW_BOLD + "1." + RESET + " View My Bookings");
                System.out.println(YELLOW_BOLD + "2." + RESET + " Book Package for Customer");
                System.out.println(YELLOW_BOLD + "3." + RESET + " Assign Guide to Booking");
                System.out.println(YELLOW_BOLD + "4." + RESET + " Cancel Booking");
                System.out.println(YELLOW_BOLD + "5." + RESET + " View My Commission");
                System.out.println(YELLOW_BOLD + "0." + RESET + " Logout");
                System.out.print(CYAN_BOLD + "Enter your choice: " + RESET);

                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 0) {
                    System.out.println(CYAN_BOLD + "Logged out successfully!" + RESET);
                    break;
                } else if (ch == 1) {
                    showMyBookings();
                } else if (ch == 2) {
                    bookPackageForCustomer();
                } else if (ch == 3) {
                    assignGuide(sc);
                } else if (ch == 4) {
                    cancelBooking(sc);
                } else if (ch == 5) {
                    viewCommission();
                } else {
                    System.out.println(YELLOW_BOLD + "Invalid choice!" + RESET);
                }

            } catch (Exception e) {
                System.out.println(YELLOW_BOLD + "Error: " + RESET + e.getMessage());
                System.out.println("Please try again.\n");
                sc.nextLine();
            }
        }
    }

    public void showMyBookings() {
        List<String> bookings = FileHandler.read("data/bookings.txt");
        System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════╗");
        System.out.println("║           " + YELLOW_BOLD + "MY BOOKINGS" + CYAN_BOLD + "               ║");
        System.out.println("╚══════════════════════════════════════╝" + RESET);

        boolean found = false;
        for (String b : bookings) {
            String[] parts = b.split(",");
            if (parts.length >= 9 && parts[8].equalsIgnoreCase("Agent:" + this.userId)) {
                found = true;
                System.out.println(YELLOW_BOLD + "Booking ID   : " + RESET + parts[0]);
                System.out.println("Package ID   : " + parts[1]);
                System.out.println("Customer ID  : " + parts[2]);
                System.out.println("Start Date   : " + parts[3]);
                System.out.println("Travelers    : " + parts[4]);
                System.out.println("Travel Mode  : " + parts[5]);
                System.out.println("Total Amount : ₹" + parts[6]);
                System.out.println("Status       : " + parts[7]);
                System.out.println(CYAN_BOLD + "----------------------------------" + RESET);
            }
        }

        if (!found) {
            System.out.println(YELLOW_BOLD + "No bookings found handled by you yet." + RESET);
        }
    }

    public void assignGuide(Scanner sc) {

        List<String> bookings = FileHandler.read("data/bookings.txt");
        List<String> guides = FileHandler.read("data/guides.txt");

        if (bookings.isEmpty()) {
            System.out.println(YELLOW_BOLD + "No bookings available to assign guides." + RESET);
            return;
        }

        List<String> agentBookings = new ArrayList<>();
        for (String b : bookings) {
            String[] p = b.split(",");
            if (p.length >= 9 &&
                    p[8].equalsIgnoreCase("Agent:" + this.userId) &&
                    p[7].equalsIgnoreCase("Confirmed")) {
                agentBookings.add(b);
            }
        }

        if (agentBookings.isEmpty()) {
            System.out.println(YELLOW_BOLD + "You have no bookings to assign a guide." + RESET);
            return;
        }

        if (guides.isEmpty()) {
            System.out.println(YELLOW_BOLD + "No guides available. Please add guides first!" + RESET);
            return;
        }

        System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════╗");
        System.out.println("║        " + YELLOW_BOLD + "AVAILABLE GUIDES" + CYAN_BOLD + "              ║");
        System.out.println("╚══════════════════════════════════════╝" + RESET);

        boolean anyGuideAvailable = false;
        for (String g : guides) {
            String[] p = g.split(",");
            if (p.length >= 5 && p[4].trim().equalsIgnoreCase("true")) {
                anyGuideAvailable = true;
                System.out.println(YELLOW_BOLD + "Guide ID  : " + RESET + p[0]);
                System.out.println("Name      : " + p[1]);
                System.out.println("Language  : " + p[2]);
                System.out.println("Experience: " + p[3] + " years");
                System.out.println(CYAN_BOLD + "----------------------------------" + RESET);
            }

        }

        if (!anyGuideAvailable) {
            System.out.println(YELLOW_BOLD + "No guides are available right now!" + RESET);
            return;
        }

        System.out.println(CYAN_BOLD + "\nYour Confirmed Bookings:" + RESET);
        for (String b : agentBookings) {
            String[] p = b.split(",");
            System.out.println(YELLOW_BOLD + "Booking ID: " + RESET + p[0] +
                    "  | Package: " + p[1] +
                    "  | Date: " + p[3] +
                    "  | Travellers: " + p[4]);
        }

        System.out.print(CYAN_BOLD + "\nEnter Booking ID to assign a guide: " + RESET);
        String bookingId = sc.nextLine().trim();

        boolean validBooking = false;
        for (String b : agentBookings) {
            String[] p = b.split(",");
            if (p[0].equals(bookingId)) {
                validBooking = true;
                break;
            }
        }

        if (!validBooking) {
            System.out.println(RED_BOLD + "Invalid Booking ID!" + RESET);
            return;
        }

        System.out.print(CYAN_BOLD + "Enter Guide ID to assign: " + RESET);
        String guideId = sc.nextLine().trim();

        boolean guide = false;
        List<String> updatedGuides = new ArrayList<>();

        for (String g : guides) {
            String[] p = g.split(",");
            if (p[0].equals(guideId)) {
                if (p[4].equalsIgnoreCase("true")) {
                    p[4] = "false";
                    guide = true;
                } else {
                    System.out.println(RED_BOLD + "Guide is not available!" + RESET);
                }
            }
            updatedGuides.add(String.join(",", p));
        }

        if (!guide){
          System.out.println("Invalid Guide Id");
          return;
        }
           

        List<String> updatedBookings = new ArrayList<>();
        for (String b : bookings) {
            String[] p = b.split(",");
            if (p[0].equals(bookingId)) {
                b += ",Guide:" + guideId;
            }
            updatedBookings.add(b);
        }

        FileHandler.rewrite("data/bookings.txt", updatedBookings);
        FileHandler.rewrite("data/guides.txt", updatedGuides);

        System.out.println(GREEN_BOLD + "\nGuide " + guideId + " assigned successfully!" + RESET);
    }

    public void cancelBooking(Scanner sc) {

        List<String> bookings = FileHandler.read("data/bookings.txt");
        if (bookings.isEmpty()) {
            System.out.println(YELLOW_BOLD + "No bookings available to cancel." + RESET);
            return;
        }

        boolean agentHasBookings = false;
        for (String b : bookings) {
            String[] parts = b.split(",");
            if (parts.length >= 9 && parts[8].equalsIgnoreCase("Agent:" + this.userId)) {
                agentHasBookings = true;
                break;
            }
        }

        if (!agentHasBookings) {
            System.out.println(YELLOW_BOLD + "You have no bookings assigned. You cannot cancel any booking." + RESET);
            return;
        }

        System.out.print(CYAN_BOLD + "Enter Booking ID to cancel: " + RESET);
        String bookingId = sc.nextLine().trim();

        boolean found = false;
        double refundAmount = 0.0;
        String customerId = "";
        List<String> updated = new ArrayList<>();

        for (String b : bookings) {
            String[] parts = b.split(",");

            if (parts.length < 9) {
                updated.add(b);
                continue;
            }

            if (parts[0].equals(bookingId) &&
                    parts[8].equalsIgnoreCase("Agent:" + this.userId)) {

                if (parts[7].equalsIgnoreCase("Cancelled by Agent")) {
                    System.out.println(RED_BOLD + "This booking is already cancelled!" + RESET);
                    return;
                }

                if (!parts[7].equalsIgnoreCase("Confirmed")) {
                    System.out.println(RED_BOLD + "Only confirmed bookings can be cancelled!" + RESET);
                    return;
                }

                parts[7] = "Cancelled by Agent";

                refundAmount = Double.parseDouble(parts[6]);
                customerId = parts[2];

                b = String.join(",", parts);
                found = true;
            }

            updated.add(b);
        }

        if (!found) {
            System.out.println(YELLOW_BOLD + "Invalid Booking ID or not assigned to you!" + RESET);
            return;
        }

        FileHandler.rewrite("data/bookings.txt", updated);

        System.out.println(YELLOW_BOLD + "Booking cancelled successfully!" + RESET);
        System.out.println(GREEN_BOLD + "Refund ₹" + refundAmount + " initiated." + RESET);

        String refundId = IDGenerator.generate("R", "data/refunds.txt");
        String refundData = refundId + "," + bookingId + "," + customerId + "," + refundAmount + ",Refunded";
        FileHandler.write("data/refunds.txt", refundData);
    }

    public void viewCommission() {
        List<String> bookings = FileHandler.read("data/bookings.txt");
        double totalCommission = 0.0;
        int confirmedCount = 0, cancelledCount = 0;

        for (String line : bookings) {
            String[] parts = line.split(",");
            if (parts.length >= 9) {
                String bookedBy = parts[8].trim();
                String status = parts[7].trim();

                if (bookedBy.equals("Agent:" + this.userId)) {
                    try {
                        double amount = Double.parseDouble(parts[6]);
                        if (status.equalsIgnoreCase("Confirmed")) {
                            totalCommission += amount * 0.10;
                            confirmedCount++;
                        } else if (status.toLowerCase().contains("cancelled")) {
                            cancelledCount++;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount format.");
                    }
                }
            }
        }

        System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════════╗");
        System.out.println("║         " + YELLOW_BOLD + "AGENT COMMISSION REPORT" + CYAN_BOLD + "       ║");
        System.out.println("╚══════════════════════════════════════════╝" + RESET);
        System.out.println(YELLOW_BOLD + "Agent ID                : " + RESET + this.userId);
        System.out.println("Confirmed Bookings      : " + confirmedCount);
        System.out.println("Cancelled Bookings      : " + cancelledCount);
        System.out.println("Commission Rate         : 10%");
        System.out.println("Total Commission Earned : ₹" + totalCommission + RESET);
        if (cancelledCount > 0) {
            System.out.println(YELLOW_BOLD + "\nNote: " + RESET + "Commission for cancelled bookings is revoked.");
        }
    }

    public void bookPackageForCustomer() {
        Scanner sc = new Scanner(System.in);

        List<String> customers = FileHandler.read("data/customers.txt");
        if (customers.isEmpty()) {
            System.out.println(RED_BOLD + "\nNo customers available to book for." + RESET);
            return;
        }

        System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════╗");
        System.out.println("        EXISTING CUSTOMERS LIST");
        System.out.println("╚══════════════════════════════════════╝" + RESET);

        for (String c : customers) {
            String[] parts = c.split(",");
            if (parts.length >= 3) {
                System.out.println(LIGHT_YELLOW + "----------------------------------");
                System.out.println("Customer ID : " + parts[0]);
                System.out.println("Name        : " + parts[1]);
                System.out.println("Email       : " + parts[2] + RESET);
            }
        }

        System.out.print(LIGHT_YELLOW + "\nEnter Customer ID to book for: " + RESET);
        String customerId = sc.nextLine();

        boolean validCustomer = false;
        for (String c : customers) {
            if (c.startsWith(customerId + ",")) {
                validCustomer = true;
                break;
            }
        }
        if (!validCustomer) {
            System.out.println(RED_BOLD + "Invalid Customer ID. Please try again!" + RESET);
            return;
        }

        TravelPackage.displayAll();

        System.out.print(LIGHT_YELLOW + "\nDo you want to search for a package by destination? (yes/no): " + RESET);
        String choice = sc.nextLine().trim().toLowerCase();
        if (choice.equals("yes")) {
            TravelPackage.searchByPlace();
        }

        System.out.print(LIGHT_YELLOW + "Enter Package ID: " + RESET);
        String packageId = sc.nextLine();

        double pricePerPerson = 0;
        for (String l : FileHandler.read("data/packages.txt")) {
            String[] p = l.split(",");
            if (p.length >= 6 && p[0].equals(packageId)) {
                try {
                    pricePerPerson = Double.parseDouble(p[5]);
                } catch (NumberFormatException ex) {
                    pricePerPerson = 0;
                }
                break;
            }
        }

        if (pricePerPerson == 0) {
            System.out.println(RED_BOLD + "Invalid Package ID. Please check again!" + RESET);
            return;
        }

        LocalDate date = null;
        while (true) {
            try {
                System.out.print(LIGHT_YELLOW + "Enter Start Date (dd/mm/yyyy): " + RESET);
                String dateStr = sc.nextLine();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                date = LocalDate.parse(dateStr, formatter);

                if (date.isBefore(LocalDate.now())) {
                    System.out.println(RED_BOLD + "You cannot book for a past date! Try again." + RESET);
                } else {
                    break;
                }
            } catch (DateTimeParseException e) {
                System.out.println(RED_BOLD + "Invalid date format!" + RESET);
            }
        }

        System.out.print(LIGHT_YELLOW + "Enter No. of Travelers: " + RESET);
        int travelers = sc.nextInt();
        sc.nextLine();

        System.out.print(LIGHT_YELLOW + "Enter Mode of Travel: " + RESET);
        String mode = sc.nextLine();

        double totalAmount = travelers * pricePerPerson;

        String bookingId = IDGenerator.generate("B", "data/bookings.txt");
        String today = date.toString();
        String status = "Confirmed";

        String bookingLine = bookingId + "," + packageId + "," + customerId + "," + today + "," +
                travelers + "," + mode + "," + totalAmount + "," + status + ",Agent:" + this.userId;

        FileHandler.write("data/bookings.txt", bookingLine);

        System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════╗");
        System.out.println("            BOOKING RECEIPT");
        System.out.println("╚══════════════════════════════════════╝" + RESET);

        System.out.println(LIGHT_YELLOW + "Booking ID  : " + bookingId);
        System.out.println("Customer ID : " + customerId);
        System.out.println("Package ID  : " + packageId);
        System.out.println("Travelers   : " + travelers);
        System.out.println("Travel Mode : " + mode);
        System.out.println("Total Amount: ₹" + totalAmount);
        System.out.println("Status      : " + status);
        System.out.println("Date        : " + today + RESET);

        System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════╗");
        System.out.println("             PAYMENT SECTION");
        System.out.println("╚══════════════════════════════════════╝" + RESET);

        System.out.print(LIGHT_YELLOW + "Enter payment mode (UPI/Card/Cash): " + RESET);
        String paymentMode = sc.nextLine();

        String paymentId = IDGenerator.generate("P", "data/payments.txt");
        String paymentLine = paymentId + "," + bookingId + "," + customerId + "," + totalAmount + "," + paymentMode
                + "," + "Paid";
        FileHandler.write("data/payments.txt", paymentLine);

        System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════════╗");
        System.out.println("               PAYMENT SLIP");
        System.out.println("╚══════════════════════════════════════╝" + RESET);

        System.out.println(LIGHT_YELLOW + "Payment ID  : " + paymentId);
        System.out.println("Booking ID  : " + bookingId);
        System.out.println("Customer ID : " + customerId);
        System.out.println("Amount Paid : ₹" + totalAmount);
        System.out.println("Mode        : " + paymentMode);
        System.out.println("Status      : Successful" + RESET);
    }

}
