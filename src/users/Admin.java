package users;

import java.util.*;
import java.time.*;
import java.time.format.*;
import utils.*;
import models.*;
import static utils.ConsoleColors.*;

public class Admin extends User {

    public Admin(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println(CYAN_BOLD + "\n╔═══════════════════════════════════════╗");
                System.out.println("║           " + YELLOW_BOLD + "ADMIN MAIN MENU" + CYAN_BOLD + "             ║");
                System.out.println("╚═══════════════════════════════════════╝" + RESET);

                System.out.println(YELLOW_BOLD + "1." + RESET + " Manage Packages");
                System.out.println(YELLOW_BOLD + "2." + RESET + " Manage Guides");
                System.out.println(YELLOW_BOLD + "3." + RESET + " View Customer Details");
                System.out.println(YELLOW_BOLD + "4." + RESET + " View All Bookings");
                System.out.println(YELLOW_BOLD + "5." + RESET + " View All Payments");
                System.out.println(YELLOW_BOLD + "0." + RESET + " Logout");

                System.out.print(CYAN_BOLD + "Enter choice: " + RESET);
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 0) {
                    System.out.println(CYAN_BOLD + "Logged out successfully!" + RESET);
                    break;
                } else if (ch == 1){
                    packageMenu(sc);
                } else if (ch == 2){
                    guideMenu(sc);
                } else if (ch == 3){
                    List<String> custs = FileHandler.read("data/customers.txt");
                    System.out.println(CYAN_BOLD + "\n╔═══════════════════════════════════╗");
                    System.out.println("║      " + YELLOW_BOLD + "REGISTERED CUSTOMERS" + CYAN_BOLD + 
                    "        ║");
                    System.out.println("╚═══════════════════════════════════╝" + RESET);
                    for (String c : custs) {
                        String[] parts = c.split(",");
                        if (parts.length >= 4) {
                            System.out.println(YELLOW_BOLD + "Customer ID: " + RESET + parts[0]);
                            System.out.println("Name       : " + parts[1]);
                            System.out.println("Email      : " + parts[2]);
                            System.out.println(CYAN_BOLD + "--------------------------------" + RESET);
                        }
                    }
                } else if (ch == 4) {
                    List<String> book = FileHandler.read("data/bookings.txt");
                    System.out.println(CYAN_BOLD + "\n╔═══════════════════════════════════╗");
                    System.out.println("║          " + YELLOW_BOLD + "ALL BOOKINGS" + CYAN_BOLD + "             ║");
                    System.out.println("╚═══════════════════════════════════╝" + RESET);
                    for (String b : book) {
                        String[] parts = b.split(",");
                        if (parts.length >= 8) {
                            System.out.println(YELLOW_BOLD + "Booking ID   : " + RESET + parts[0]);
                            System.out.println("Package ID   : " + parts[1]);
                            System.out.println("Customer ID  : " + parts[2]);
                            System.out.println("Start Date   : " + parts[3]);
                            System.out.println("Travelers    : " + parts[4]);
                            System.out.println("Travel Mode  : " + parts[5]);
                            System.out.println("Total Amount : ₹" + parts[6]);
                            System.out.println("Status       : " + parts[7]);
                            System.out.println(CYAN_BOLD + "--------------------------------" + RESET);
                        }
                    }
                } else if (ch == 5) {
                    System.out.println(CYAN_BOLD + "\n╔═══════════════════════════════════╗");
                System.out.println("║      " + YELLOW_BOLD + "ALL PAYMENTS (WITH REFUNDS)"+CYAN_BOLD+"  ║"); 
                    System.out.println("╚═══════════════════════════════════╝" + RESET);

                    List<String> payments = FileHandler.read("data/payments.txt");
                    List<String> refunds = FileHandler.read("data/refunds.txt");

                    for (String p : payments) {
                        String[] parts = p.split(",");
                        if (parts.length >= 6) {
                            String paymentId = parts[0];
                            String bookingId = parts[1];
                            String customerId = parts[2];
                            String amount = parts[3];
                            String date = parts[4];
                            String status = parts[5];

                            boolean refunded = false;
                            for (String r : refunds) {
                                String[] refParts = r.split(",");
                                if (refParts.length >= 5 && refParts[1].equals(bookingId)) {
                                    refunded = true;
                                    break;
                                }
                            }

                            System.out.println(YELLOW_BOLD + "Payment ID : " + RESET + paymentId);
                            System.out.println("Booking ID : " + bookingId);
                            System.out.println("Customer ID: " + customerId);
                            System.out.println("Amount     : ₹" + amount);
                            System.out.println("Date       : " + date);
                            System.out.println("Status     : " + (refunded ? CYAN_BOLD + "Refunded" : status) + RESET);

                            if (refunded) {
                                System.out.println(YELLOW_BOLD + "Note: " + RESET + "Amount refunded to customer's account.");
                            }
                            System.out.println(CYAN_BOLD + "--------------------------------" + RESET);
                        }
                    }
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

    public void packageMenu(Scanner sc) {
        while (true) {
            try {
                System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════╗");
                System.out.println("║        " + YELLOW_BOLD + "PACKAGE MANAGEMENT" + CYAN_BOLD + 
                "        ║");
                System.out.println("╚══════════════════════════════════╝" + RESET);

                System.out.println(YELLOW_BOLD + "1." + RESET + " Add Package");
                System.out.println(YELLOW_BOLD + "2." + RESET + " Update Package");
                System.out.println(YELLOW_BOLD + "3." + RESET + " Delete Package");
                System.out.println(YELLOW_BOLD + "4." + RESET + " View All Packages");
                System.out.println(YELLOW_BOLD + "5." + RESET + " Search by Destination");
                System.out.println(YELLOW_BOLD + "0." + RESET + " Back");

                System.out.print(CYAN_BOLD + "Enter choice: " + RESET);
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 0)
                    break;
                else if (ch == 1) {
                    String pid = IDGenerator.generate("PK", "data/packages.txt");
                    System.out.println(CYAN_BOLD + "Generated Package ID: " + RESET + pid);
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Destination: ");
                    String dest = sc.nextLine();
                    System.out.print("Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Duration: ");
                    int dur = sc.nextInt();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    TravelPackage tp = new TravelPackage(pid, name, dest, desc, dur, price);
                    tp.saveToFile();
                    System.out.println(YELLOW_BOLD + "Package added successfully!" + RESET);
                } else if (ch == 2) {
                    TravelPackage.updatePackage();
                } else if (ch == 3) {
                    TravelPackage.removePackage();
                } else if (ch == 4) {
                    TravelPackage.displayAll();
                } else if (ch == 5) {
                    TravelPackage.searchByPlace();
                } else {
                    System.out.println(YELLOW_BOLD + "Invalid choice!" + RESET);
                }

            } catch (Exception e) {
                System.out.println(YELLOW_BOLD + "Error: " + RESET + e.getMessage());
                sc.nextLine();
            }
        }
    }

    public void guideMenu(Scanner sc) {
        while (true) {
            try {
                System.out.println(CYAN_BOLD + "\n╔══════════════════════════════════╗");
            System.out.println("║          " + YELLOW_BOLD + "GUIDE MANAGEMENT" + CYAN_BOLD + "        ║");
                System.out.println("╚══════════════════════════════════╝" + RESET);

                System.out.println(YELLOW_BOLD + "1." + RESET + " Add Guide");
                System.out.println(YELLOW_BOLD + "2." + RESET + " Update Guide");
                System.out.println(YELLOW_BOLD + "3." + RESET + " Remove Guide");
                System.out.println(YELLOW_BOLD + "4." + RESET + " View Guides");
                System.out.println(YELLOW_BOLD + "0." + RESET + " Back");

                System.out.print(CYAN_BOLD + "Enter choice: " + RESET);
                int ch = sc.nextInt();
                sc.nextLine();

                if(ch == 0)
                    break;
                else if (ch == 1) {
                    String gid = IDGenerator.generate("G", "data/guides.txt");
                    System.out.println(CYAN_BOLD + "Generated Guide ID: " + RESET + gid);
                    System.out.print("Name: ");
                    String gname = sc.nextLine();
                    System.out.print("Language(hyphen separated): ");
                    String lang = sc.nextLine();
                    System.out.print("Experience: ");
                    int exp = sc.nextInt();
                    sc.nextLine();

                    Guide g = new Guide(gid, gname, lang, exp, true);
                    g.saveToFile();
                    System.out.println(YELLOW_BOLD + "Guide added successfully!" + RESET);
                } 
                
                else if(ch == 2){
                    Guide.updateGuide();
                } 
                
                else if(ch == 3){
                    Guide.removeGuide();
                } 
                
                else if(ch == 4){
                    Guide.viewGuides();
                } 
                
                else {
                    System.out.println(YELLOW_BOLD + "Invalid choice!" + RESET);
                }

            } catch (Exception e) {
                System.out.println(YELLOW_BOLD + "Error: " + RESET + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
