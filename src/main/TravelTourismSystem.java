package main;

import java.util.*;
import users.*;
import models.*;
import utils.*;
import static utils.ConsoleColors.*;

public class TravelTourismSystem {
    public static boolean isValidEmail(String email) {
        return email.contains("@")
                && email.contains(".")
                && email.indexOf("@") < email.lastIndexOf(".");
    }

    public static void main(String[] args) {
        FileHandler.ensureFiles();
        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin("A001", "Admin", "admin@travel.com", "admin123");
        TravelAgent agent = new TravelAgent("T001", "Agent", "agent@travel.com", "agent123");

        System.out.println(PINK_BOLD_BRIGHT +
                "\n" +
                "        *──────────────────────────────────────────*\n" +
                "        │            WONDER TOURISM                │\n" +
                "        │    “Where every journey blooms a new.”   │\n" +
                "        *──────────────────────────────────────────*\n" +
                "\n" +
                RESET);

        System.out.println(YELLOW_BOLD + "\nUnlock Your Next Adventure! ");
        System.out
                .println(WHITE_BOLD + "Explore, Dream, Discover — because memories are the best souvenirs!\n" + RESET);

        System.out.println(BLUE_BOLD_BRIGHT + "──────────────────────────────────────────────");
        System.out.println("       Featured Travel Deals ");
        System.out.println("──────────────────────────────────────────────" + RESET);
        System.out.println(GREEN_BOLD + "Goa Getaway - 3 Nights @ ₹12,499 (Beach + Cruise!)");
        System.out.println("Mystical Manali - 5 Nights @ ₹18,999 (Snow + Trek)");
        System.out.println("Royal Rajasthan - 4 Nights @ ₹15,999 (Palaces + Culture)");
        System.out.println("Maldives Escape - 3 Nights @ ₹29,999 (Resort + Water Villa)" + RESET);

        System.out.println(YELLOW_BOLD_BRIGHT + "\nEarly birds get "
                + GREEN_BOLD_BRIGHT + "FLAT 25% OFF! " + RESET);
        System.out.println(CYAN_BOLD_BRIGHT + "Book now, explore more, and live your dream vacation" + RESET);

        System.out.println(PURPLE_BOLD + "──────────────────────────────────────────────" + RESET);

        while (true) {

            System.out.println(CYAN_BOLD_BRIGHT + "\n╔══════════════════════════════════════════╗");
            System.out.println("║                 LOGIN                    ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║ 1. Customer Login                        ║");
            System.out.println("║ 2. Admin Login                           ║");
            System.out.println("║ 3. Agent Login                           ║");
            System.out.println("║ 4. Register New Customer                 ║");
            System.out.println("║ 0. Exit                                  ║");
            System.out.println("╚══════════════════════════════════════════╝" + RESET);
            System.out.print(YELLOW_BOLD + "Enter your choice: " + RESET);

            int ch;
            try {
                ch = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println(RED_BOLD + "Please enter a valid choice!" + RESET);
                sc.nextLine();
                continue;
            }

            if (ch == 0) {
                System.out
                        .println(GREEN_BOLD + "\nThank you for visiting Wonder Tourism! Safe travels ahead! " + RESET);
                break;
            } else if (ch == 2) {
                System.out.print("Enter Admin Email: ");
                String e = sc.nextLine();
                if (!isValidEmail(e)) {
                    System.out.println(RED_BOLD + "Invalid Email Format! Try again." + RESET);
                    continue;
                }
                System.out.print("Enter Password: ");
                String p = sc.nextLine();

                if (admin.getEmail().equals(e) && admin.getPassword().equals(p)) {
                    System.out.println(GREEN_BOLD + "Admin login successful!" + RESET);
                    admin.menu();
                } else {
                    System.out.println(RED_BOLD + "Invalid Admin credentials! Try again." + RESET);
                }
            } else if (ch == 3) {
                System.out.print("Enter Agent Email: ");
                String e = sc.nextLine();
                if (!isValidEmail(e)) {
                    System.out.println(RED_BOLD + "Invalid Email Format! Try again." + RESET);
                    continue;
                }
                System.out.print("Enter Password: ");
                String p = sc.nextLine();

                if (agent.getEmail().equals(e) && agent.getPassword().equals(p)) {
                    System.out.println(GREEN_BOLD + "Agent login successful!" + RESET);
                    agent.menu();
                } else {
                    System.out.println(RED_BOLD + "Invalid Agent credentials! Try again." + RESET);
                }
            } else if (ch == 1) {
                System.out.print("Enter Email: ");
                String e = sc.nextLine();
                if (!isValidEmail(e)) {
                    System.out.println(RED_BOLD + "Invalid Email Format! Try again." + RESET);
                    continue;
                }
                System.out.print("Enter Password: ");
                String p = sc.nextLine();

                List<String> lines = FileHandler.read("data/customers.txt");
                boolean found = false;
                for (String l : lines) {
                    String[] c = l.split(",");
                    if (c.length >= 4 && c[2].equals(e) && c[3].equals(p)) {
                        System.out.println(GREEN_BOLD + "Customer login successful!" + RESET);
                        Customer cust = new Customer(c[0], c[1], c[2], c[3]);
                        cust.menu();
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println(RED_BOLD + "Invalid Customer credentials!" + RESET);
                }
            } else if (ch == 4) {
                System.out.println("\n" + CYAN_BOLD + "==== Customer Registration ====" + RESET);
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                String email;
                while (true) {
                    System.out.print("Enter Email: ");
                    email = sc.nextLine();
                    if (!isValidEmail(email)) {
                        System.out.println(RED_BOLD + "Invalid Email Format! Try again." + RESET);
                        continue;
                    }
                    boolean exists = false;

                    List<String> customers = FileHandler.read("data/customers.txt");
                    for (String c : customers) {
                        String[] parts = c.split(",");
                        if (parts.length >= 3 && parts[2].equalsIgnoreCase(email)) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println(RED_BOLD + "This email is already registered. Try again." + RESET);
                    } else {
                        break;
                    }
                }

                String pass;
                while (true) {
                    System.out.print("Enter Password (min 4 characters): ");
                    pass = sc.nextLine();
                    if (pass.length() < 4) {
                        System.out.println(RED_BOLD + "Password too short! Try again." + RESET);
                    } else {
                        break;
                    }
                }

                List<String> custLines = FileHandler.read("data/customers.txt");
                String id = "C" + (custLines.size());

                String data = id + "," + name + "," + email + "," + pass;
                FileHandler.write("data/customers.txt", data);
                System.out.println(GREEN_BOLD + "\nCustomer registered successfully!" + RESET);
                System.out.println(YELLOW_BOLD + "Your Customer ID: " + id + RESET);
            } else {
                System.out.println(RED_BOLD + "Invalid choice!" + RESET);
            }
        }
    }
}
