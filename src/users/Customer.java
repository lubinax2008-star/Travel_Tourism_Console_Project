package users;

import java.util.*;
import java.time.*;
import java.time.format.*;
import utils.*;
import models.*;
import static utils.ConsoleColors.*;

public class Customer extends User {
    public Customer(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println(CYAN_BOLD + "\n╔════════════════════════════════════════════╗");
                System.out.println("               CUSTOMER MENU");
                System.out.println("╚════════════════════════════════════════════╝" + RESET);
                System.out.println(LIGHT_YELLOW + "1. View Packages");
                System.out.println("2. Search Packages");
                System.out.println("3. Book a Package");
                System.out.println("4. View My Bookings");
                System.out.println("5. Choose Guide");
                System.out.println("6. Cancel Booking");
                System.out.println("0. Logout" + RESET);
                System.out.print(CYAN_BOLD + "Enter choice: " + RESET);

                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 0) {
                    System.out.println(GREEN_BOLD + "\nLogged out successfully!" + RESET);
                    break;
                } else if (ch == 1) {
                    System.out.println(YELLOW_BOLD + "\nNOTE: " + RESET +
                            PINK_BOLD_BRIGHT + "Remember the PACKAGE ID for the booking process!" + RESET);
                    TravelPackage.displayAll();
                } else if (ch == 2) {
                    TravelPackage.searchByPlace();
                } else if (ch == 3) {
                    System.out.println(CYAN_BOLD + "\n╔════════════════════════════════╗");
                    System.out.println("           BOOK PACKAGE");
                    System.out.println("╚════════════════════════════════╝" + RESET);

                    String bid = IDGenerator.generate("B", "data/bookings.txt");

                    System.out.print(LIGHT_YELLOW + "Enter Package ID: " + RESET);
                    String pid = sc.nextLine();

                    List<String> packages = FileHandler.read("data/packages.txt");
                    boolean packageFound = false;
                    double price = 0;

                    for (String pkg : packages) {
                        String[] p = pkg.split(",");
                        if (p.length >= 6 && p[0].equalsIgnoreCase(pid)) {
                            packageFound = true;
                            price = Double.parseDouble(p[5]);
                            break;
                        }
                    }

                    if (!packageFound) {
                        System.out.println(RED_BOLD + "Invalid Package ID! Please try again." + RESET);
                        continue;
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
                            } else
                                break;
                        } catch (DateTimeParseException e) {
                            System.out.println(RED_BOLD + "Invalid date format!" + RESET);
                        }
                    }

                    System.out.print(LIGHT_YELLOW + "Enter No. of Travelers: " + RESET);
                    int trav = sc.nextInt();
                    sc.nextLine();
                    System.out.print(LIGHT_YELLOW + "Enter Travel Mode: " + RESET);
                    String mode = sc.nextLine();

                    double total = trav * price;

                    Booking b = new Booking(bid, pid, userId, date.toString(), trav, mode, total, "Confirmed");
                    b.saveToFile();

                    System.out.println(CYAN_BOLD + "\n===============================");
                    System.out.println("           BOOKING RECEIPT");
                    System.out.println("================================" + RESET);
                    System.out.println(LIGHT_YELLOW + "Booking ID   : " + bid);
                    System.out.println("Package ID   : " + pid);
                    System.out.println("Customer ID  : " + userId);
                    System.out.println("Date         : " + date);
                    System.out.println("Travelers    : " + trav);
                    System.out.println("Mode         : " + mode);
                    System.out.println("Total Amount : ₹" + total);
                    System.out.println("Status       : Confirmed" + RESET);

                    System.out.println(CYAN_BOLD_BRIGHT +
                            "\n╔══════════════════════════════════════╗");
                    System.out.println("            PAYMENT  SUMMARY");
                    System.out.println("╚══════════════════════════════════════╝" + RESET);

                    String payId = IDGenerator.generate("P", "data/payments.txt");

                    System.out.print(LIGHT_YELLOW + "Select Payment Mode (UPI / Card / Cash): " + RESET);
                    String payMode = sc.nextLine();

                    Payment payment = new Payment(payId, bid, userId, total, payMode, "Paid");
                    payment.saveToFile();

                    System.out.println(CYAN_BOLD +
                            "\n────────────────────────────────────────" + RESET);
                    System.out.println(PINK_BOLD_BRIGHT + " Payment ID     : " + RESET + payId);
                    System.out.println(PINK_BOLD_BRIGHT + " Booking ID     : " + RESET + bid);
                    System.out.println(PINK_BOLD_BRIGHT + " Customer ID    : " + RESET + userId);
                    System.out.println(PINK_BOLD_BRIGHT + " Amount Paid    : " + RESET + "₹" + total);
                    System.out.println(PINK_BOLD_BRIGHT + " Payment Mode   : " + RESET + payMode);
                    System.out.println(PINK_BOLD_BRIGHT + " Status         : " + GREEN_BOLD + "PAID" + RESET);
                    System.out.println(CYAN_BOLD +
                            "────────────────────────────────────────" + RESET);

                    System.out.println(GREEN_BOLD_BRIGHT +
                            "\nPayment Successful! Thank you for choosing Wonder Tourism."
                            + RESET);

                } else if (ch == 4) {
                    System.out.println(CYAN_BOLD +
                            "\n╔══════════════════════════════╗\n" +
                            "          MY BOOKINGS\n" +
                            "╚══════════════════════════════╝" + RESET);

                    List<String> bookings = FileHandler.read("data/bookings.txt");
                    boolean found = false;

                    for (String b : bookings) {
                        String[] parts = b.split(",");

                        if (parts.length >= 8 && parts[2].equals(userId)) {

                            if (!found) {
                                System.out.println(GREEN_BOLD + "\nYour Previous Bookings:" + RESET);
                                found = true;
                            }

                            System.out.println(CYAN_BOLD +
                                    "\n----------------------------------------" + RESET);
                            System.out.println(CYAN_BOLD + "Booking ID     : " + RESET + parts[0]);
                            System.out.println(CYAN_BOLD + "Package ID     : " + RESET + parts[1]);
                            System.out.println(CYAN_BOLD + "Date           : " + RESET + parts[3]);
                            System.out.println(CYAN_BOLD + "Travelers      : " + RESET + parts[4]);
                            System.out.println(CYAN_BOLD + "Mode           : " + RESET + parts[5]);
                            System.out.println(CYAN_BOLD + "Amount         : " + RESET + "₹" + parts[6]);
                            System.out.println(CYAN_BOLD + "Status         : " + RESET + parts[7]);

                            if (parts.length >= 9 && !parts[8].equalsIgnoreCase("NONE")) {
                                System.out.println(CYAN_BOLD + "Guide Assigned : " + RESET + parts[8]);
                            } else {
                                System.out.println(YELLOW_BOLD + "Guide Assigned : " + RESET + "Not Assigned");
                            }

                        }
                    }

                    if (!found) {
                        System.out.println(YELLOW_BOLD +
                                "\nYou have no previous bookings." + RESET);
                    }
                }

                else if (ch == 5) {

                    List<String> bookings = FileHandler.read("data/bookings.txt");
                    List<String> guides = FileHandler.read("data/guides.txt");

                    if (bookings.isEmpty()) {
                        System.out.println(YELLOW_BOLD + "No bookings available." + RESET);
                        continue;
                    }

                    List<String> customerBookings = new ArrayList<>();
                    for (String b : bookings) {
                        String[] p = b.split(",");
                        if (p.length >= 9 &&
                                p[2].trim().equals(this.userId) &&
                                p[7].trim().equalsIgnoreCase("Confirmed")) {

                            customerBookings.add(b);
                        }
                    }

                    if (customerBookings.isEmpty()) {
                        System.out.println(YELLOW_BOLD + "You have no confirmed bookings." + RESET);
                        continue;
                    }

                    if (guides.isEmpty()) {
                        System.out.println(YELLOW_BOLD + "No guides available." + RESET);
                        continue;
                    }

                    System.out.println(CYAN_BOLD + "\n╔════════════════════════════════════════╗");
                    System.out.println("║            AVAILABLE GUIDES            ║");
                    System.out.println("╚════════════════════════════════════════╝" + RESET);

                    boolean guideAvailable = false;

                    for (String g : guides) {
                        String[] p = g.split(",");
                        if (p.length >= 5 && p[4].trim().equalsIgnoreCase("true")) {
                            guideAvailable = true;
                            System.out.println(YELLOW_BOLD + "Guide ID     : " + RESET + p[0]);
                            System.out.println("Name         : " + p[1]);
                            System.out.println("Language     : " + p[2]);
                            System.out.println("Experience   : " + p[3] + " years");
                            System.out.println(CYAN + "-------------------------------------" + RESET);
                        }
                    }

                    if (!guideAvailable) {
                        System.out.println(RED_BOLD + "No guide is available right now!" + RESET);
                        continue;
                    }

                    System.out.println(CYAN_BOLD + "\nYour Confirmed Bookings:" + RESET);
                    for (String b : customerBookings) {
                        String[] p = b.split(",");
                        System.out.println(YELLOW_BOLD + "Booking ID: " + RESET + p[0] +
                                CYAN + " | Package: " + RESET + p[1] +
                                CYAN + " | Date: " + RESET + p[3] +
                                CYAN + " | Travellers: " + RESET + p[4]);
                    }

                    System.out.print(CYAN_BOLD + "\nEnter Booking ID to assign a guide: " + RESET);
                    String bookingId = sc.nextLine().trim();

                    boolean validBooking = false;
                    for (String b : customerBookings) {
                        if (b.split(",")[0].equals(bookingId)) {
                            validBooking = true;
                            break;
                        }
                    }

                    if (!validBooking) {
                        System.out.println(RED_BOLD + "Invalid Booking ID!" + RESET);
                        continue;
                    }

                    System.out.print(CYAN_BOLD + "Enter Guide ID to assign: " + RESET);
                    String guideId = sc.nextLine().trim();

                    boolean guideFound = false;
                    List<String> updatedGuides = new ArrayList<>();

                    for (String g : guides) {
                        String[] p = g.split(",");
                        if (p[0].equals(guideId)){
                            if (p[4].trim().equalsIgnoreCase("true")) {
                                p[4] = "false";
                                guideFound = true;
                            } 
                            else {
                                System.out.println(RED_BOLD + "Guide is not available!" + RESET);
                                continue;
                            }
                        }
                        updatedGuides.add(String.join(",", p));
                    }

                    if (!guideFound) {
                        System.out.println(RED_BOLD + "Invalid Guide ID!" + RESET);
                        continue;
                    }

                    List<String> updatedBookings = new ArrayList<>();

                    for (String b : bookings) {
                        String[] p = b.split(",");

                        if (p[0].equals(bookingId)) {
                            p[8] = guideId; 
                        }

                        updatedBookings.add(String.join(",", p));
                    }

                    FileHandler.rewrite("data/bookings.txt", updatedBookings);
                    FileHandler.rewrite("data/guides.txt", updatedGuides);

                    System.out.println(GREEN_BOLD + "\n Guide " + guideId + " assigned successfully!" + RESET);
                } else if (ch == 6) {
                    System.out.println(CYAN_BOLD + "\n╔════════════════════════════════╗");
                    System.out.println("           " + YELLOW_BOLD + "CANCEL BOOKING" + CYAN_BOLD);
                    System.out.println("╚════════════════════════════════╝" + RESET);

                    List<String> allBookings = FileHandler.read("data/bookings.txt");
                    List<String> activeBookings = new ArrayList<>();

                    for (String b : allBookings) {
                        String[] parts = b.split(",");

                        if (parts.length >= 8 &&
                                parts[2].equals(userId) &&
                                !parts[7].equalsIgnoreCase("Cancelled by Customer")) {

                            activeBookings.add(b);
                        }
                    }

                    if (activeBookings.isEmpty()) {
                        System.out.println(YELLOW_BOLD + "You have no active bookings to cancel." + RESET);
                        continue;
                    }

                    System.out.println(GREEN_BOLD + "\nYour Active Bookings:" + RESET);
                    for (String b : activeBookings) {
                        String[] parts = b.split(",");
                        System.out.println(YELLOW_BOLD + "Booking ID : " + RESET + parts[0]);
                        System.out.println(YELLOW_BOLD + "Package ID : " + RESET + parts[1]);
                        System.out.println(YELLOW_BOLD + "Status     : " + RESET + parts[7]);
                        System.out.println(CYAN_BOLD + "-------------------------------------------" + RESET);
                    }

                    System.out.print(CYAN_BOLD + "\nEnter Booking ID to cancel: " + RESET);
                    String bid = sc.nextLine().trim();

                    boolean found = false;
                    double refundAmount = 0;
                    List<String> updated = new ArrayList<>();

                    for (String b : allBookings) {
                        String[] parts = b.split(",");

                        if (parts.length >= 8 &&
                                parts[0].equals(bid) &&
                                parts[2].equals(userId)) {

                            if (parts[7].equalsIgnoreCase("Cancelled by Customer")) {
                                System.out.println(RED_BOLD + "This booking is already cancelled!" + RESET);
                                found = true;
                                updated.add(b);
                                continue;
                            }

                            parts[7] = "Cancelled by Customer";
                            refundAmount = Double.parseDouble(parts[6]);
                            b = String.join(",", parts);
                            found = true;
                        }

                        updated.add(b);
                    }

                    if (found) {
                        FileHandler.rewrite("data/bookings.txt", updated);

                        System.out.println(GREEN_BOLD + "\nBooking " + bid + " cancelled successfully!" + RESET);
                        System.out.println(YELLOW_BOLD + "Refund Initiated!" + RESET);
                        System.out.println("Amount ₹" + refundAmount + " will be credited within 2-3 working days.");

                        try {
                            String refundId = IDGenerator.generate("R", "data/refunds.txt");
                            String refundData = refundId + "," + bid + "," + userId + "," + refundAmount + ",Refunded";
                            FileHandler.write("data/refunds.txt", refundData);
                        } catch (Exception e) {
                            System.out.println(RED_BOLD + "Error logging refund: " + e.getMessage() + RESET);
                        }

                    } else {
                        System.out.println(RED_BOLD + "Invalid Booking ID!" + RESET);
                    }
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again.\n");
                sc.nextLine();
            }
        }
    }
}
