package models;

import java.util.*;
import java.time.*;
import java.time.format.*;
import utils.*;
import static utils.ConsoleColors.*;

public class TravelPackage {
    String packageId, name, destination, description;
    int duration;
    double pricePerPerson;

    public TravelPackage(String packageId, String name, String destination, String description, int duration,
            double pricePerPerson) {
        this.packageId = packageId;
        this.name = name;
        this.destination = destination;
        this.description = description;
        this.duration = duration;
        this.pricePerPerson = pricePerPerson;
    }

    public void saveToFile() {
        try {
            String data = packageId + "," + name + "," + destination + "," + description + "," + duration + "," + pricePerPerson;
            FileHandler.write("data/packages.txt", data);
            
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error saving package: " + e.getMessage() + RESET);
        }
    }

    public static void displayAll() {
    try {
        System.out.println(
            BLUE_BOLD +
            "\n╔══════════════════════════════════════════╗\n" +
            "║        AVAILABLE TRAVEL PACKAGES         ║\n" +
            "╚══════════════════════════════════════════╝" +
            RESET
        );
       


        List<String> lines = FileHandler.read("data/packages.txt");

        if (lines.isEmpty()) {
            System.out.println(YELLOW_BOLD + "No packages available!" + RESET);
            return;
        }

        for (String l : lines) {
            String[] p = l.split(",");
            if (p.length >= 6) {

                System.out.println(BLUE_BOLD +
                    "\n┌───────────────────────────────────────────────────────────────┐" + RESET);

                System.out.println(CYAN_BOLD + " Package ID     : " + RESET + p[0]);
                System.out.println(CYAN_BOLD + " Name           : " + RESET + p[1]);
                System.out.println(CYAN_BOLD + " Destination    : " + RESET + p[2]);
                System.out.println(CYAN_BOLD + " Description    : " + RESET + p[3]);
                System.out.println(CYAN_BOLD + " Duration       : " + RESET + p[4] + " days");
                System.out.println(CYAN_BOLD + " Price/Person   : " + RESET + "₹" + p[5]);

                System.out.println(BLUE_BOLD +
                    "└───────────────────────────────────────────────────────────────┘" +
                    RESET);
            }
        }

    } catch (Exception e) {
        System.out.println(
            RED_BOLD + "Error displaying packages: " + e.getMessage() + RESET
        );
    }
}


    public static void searchByPlace() {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print(PURPLE_BOLD + "\nEnter destination or place to search: " + RESET);
            String place = sc.nextLine().trim().toLowerCase();

            List<String> lines = FileHandler.read("data/packages.txt");
            boolean found = false;

            System.out.println(BLUE_BOLD + "\n===== Matching Travel Packages =====" + RESET);

            for (String l : lines) {
                if (l.toLowerCase().contains(place)) {
                    String[] p = l.split(",");
                    if (p.length >= 6) {
                        System.out.println(CYAN_BOLD + "\nPackage ID     : " + RESET + p[0]);
                        System.out.println(CYAN_BOLD + "Name           : " + RESET + p[1]);
                        System.out.println(CYAN_BOLD + "Destination    : " + RESET + p[2]);
                        System.out.println(CYAN_BOLD + "Description    : " + RESET + p[3]);
                        System.out.println(CYAN_BOLD + "Duration       : " + RESET + p[4] + " days");
                        System.out.println(CYAN_BOLD + "Price/Person   : " + RESET + "₹" + p[5]);
                        System.out.println(GREEN + "----------------------------------" + RESET);
                        found = true;
                    }
                }
            }

            if (!found) {
                System.out.println(YELLOW_BOLD + "No packages found for that destination!" + RESET);
            }
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error in searching: " + e.getMessage() + RESET);
        }
    }

    public static void updatePackage() {
        Scanner sc = new Scanner(System.in);
        try {
            List<String> packages = FileHandler.read("data/packages.txt");
            System.out.print(PURPLE_BOLD + "Enter Package ID to update: " + RESET);
            String pid = sc.nextLine();

            boolean found = false;
            List<String> updated = new ArrayList<>();

            for (String line : packages) {
                String[] parts = line.split(",");
                if (parts[0].equalsIgnoreCase(pid)) {
                    found = true;
                    System.out.println(YELLOW_BOLD + "\nExisting Package Details:" + RESET);
                    System.out.println("Name        : " + parts[1]);
                    System.out.println("Destination : " + parts[2]);
                    System.out.println("Description : " + parts[3]);
                    System.out.println("Duration    : " + parts[4]);
                    System.out.println("Price       : " + parts[5]);

                    System.out.print(PURPLE_BOLD + "Enter New Name: " + RESET);
                    String name = sc.nextLine();
                    System.out.print(PURPLE_BOLD + "Enter New Destination: " + RESET);
                    String dest = sc.nextLine();
                    System.out.print(PURPLE_BOLD + "Enter New Description: " + RESET);
                    String desc = sc.nextLine();
                    System.out.print(PURPLE_BOLD + "Enter New Duration (days): " + RESET);
                    int dur = sc.nextInt();
                    System.out.print(PURPLE_BOLD + "Enter New Price per Person: " + RESET);
                    double price = sc.nextDouble();
                    sc.nextLine();

                    String newLine = pid + "," + name + "," + dest + "," + desc + "," + dur + "," + price;
                    updated.add(newLine);
                    System.out.println(GREEN_BOLD + "\nPackage updated successfully!" + RESET);
                } else {
                    updated.add(line);
                }
            }

            if (!found) {
                System.out.println(RED_BOLD + "Package ID not found!" + RESET);
            } else {
                FileHandler.rewrite("data/packages.txt", updated);
            }
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error updating package: " + e.getMessage() + RESET);
        }
    }

    public static void removePackage() {
        Scanner sc = new Scanner(System.in);
        try {
            List<String> packages = FileHandler.read("data/packages.txt");
            System.out.print(PURPLE_BOLD + "Enter Package ID to remove: " + RESET);
            String pid = sc.nextLine();

            boolean found = false;
            List<String> remaining = new ArrayList<>();

            for (String line : packages) {
                String[] parts = line.split(",");
                if (parts[0].equalsIgnoreCase(pid)) {
                    found = true;
                    System.out.println(RED_BOLD + "Package " + parts[1] + " removed successfully!" + RESET);
                } else {
                    remaining.add(line);
                }
            }

            if (!found) {
                System.out.println(RED_BOLD + "Package ID not found!" + RESET);
            } else {
                FileHandler.rewrite("data/packages.txt", remaining);
            }
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error removing package: " + e.getMessage() + RESET);
        }
    }
}
