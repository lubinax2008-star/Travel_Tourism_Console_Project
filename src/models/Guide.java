package models;

import java.util.*;
import java.time.*;                  
import java.time.format.*;
import utils.*; 
import static utils.ConsoleColors.*;

public class Guide {
    String guideId, name, language;
    int experience;
    boolean available;

    public Guide(String guideId, String name, String language, int experience, boolean available) {
        this.guideId = guideId;
        this.name = name;
        this.language = language;
        this.experience = experience;
        this.available = available;
    }

    public void saveToFile() {
        try {
            String data = guideId + "," + name + "," + language + "," + experience + "," + available;
            FileHandler.write("data/guides.txt", data);
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error saving guide: " + e.getMessage() + RESET);
        }
    }

    public static void viewGuides() {
        try {
            System.out.println("\n" + YELLOW_BOLD + "╔══════════════════════════════════════════╗");
            System.out.println("║              GUIDE DETAILS               ║");
            System.out.println("╚══════════════════════════════════════════╝" + RESET);

            List<String> lines = FileHandler.read("data/guides.txt");
            boolean found = false;

            for (String g : lines) {
                String[] parts = g.split(",");
                if (parts.length >= 5) {
                    found = true;
                    System.out.println(CYAN_BOLD + "Guide ID   : " + parts[0]);
                    System.out.println("Name       : " + parts[1]);
                    System.out.println("Language   : " + parts[2]);
                    System.out.println("Experience : " + parts[3] + " years");
                    System.out.println("Available  : " + parts[4]);
                    System.out.println("--------------------------------------------" + RESET);
                }
            }

            if (!found) {
                System.out.println(RED_BOLD + "No guides found in the system." + RESET);
            }
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error viewing guides: " + e.getMessage() + RESET);
        }
    }

    public static void updateGuide() {
        Scanner sc = new Scanner(System.in);
        try {
            List<String> guides = FileHandler.read("data/guides.txt");
            System.out.println("\n" + YELLOW_BOLD + "╔══════════════════════════════════════╗");
            System.out.println("║            UPDATE GUIDE              ║");
            System.out.println("╚══════════════════════════════════════╝" + RESET);

            System.out.print(CYAN_BOLD + "Enter Guide ID to update: " + RESET);
            String gid = sc.nextLine();

            boolean found = false;
            List<String> updated = new ArrayList<>();

            for (String line : guides) {
                String[] parts = line.split(",");
                if (parts[0].equalsIgnoreCase(gid)) {
                    found = true;
                    System.out.println(CYAN_BOLD + "\nExisting Guide Details:" + RESET);
                    System.out.println("Name       : " + parts[1]);
                    System.out.println("Language(hyphen seperated): " + parts[2]);
                    System.out.println("Experience : " + parts[3]);
                    System.out.println("Available  : " + parts[4]);

                    System.out.print("\nEnter New Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter New Language(hyphen seperated): ");
                    String lang = sc.nextLine();
                    System.out.print("Enter New Experience (years): ");
                    int exp = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Availability (true/false): ");
                    boolean avail = sc.nextBoolean();
                    sc.nextLine();

                    String newLine = gid + "," + name + "," + lang + "," + exp + "," + avail;
                    updated.add(newLine);
                    System.out.println(GREEN_BOLD + "\nGuide updated successfully!" + RESET);
                } else {
                    updated.add(line);
                }
            }

            if (!found) {
                System.out.println(RED_BOLD + "Guide ID not found!" + RESET);
            } else {
                FileHandler.rewrite("data/guides.txt", updated);
            }
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error updating guide: " + e.getMessage() + RESET);
        }
    }

    public static void removeGuide() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("\n" + YELLOW_BOLD + "╔══════════════════════════════════════╗");
            System.out.println("║            REMOVE GUIDE              ║");
            System.out.println("╚══════════════════════════════════════╝" + RESET);

            List<String> guides = FileHandler.read("data/guides.txt");
            System.out.print(CYAN_BOLD + "Enter Guide ID to remove: " + RESET);
            String gid = sc.nextLine();

            boolean found = false;
            List<String> remaining = new ArrayList<>();

            for (String line : guides) {
                String[] parts = line.split(",");
                if (parts[0].equalsIgnoreCase(gid)) {
                    found = true;
                    System.out.println(GREEN_BOLD + "Guide " + parts[1] + " removed successfully!" + RESET);
                } else {
                    remaining.add(line);
                }
            }

            if (!found) {
                System.out.println(RED_BOLD + "Guide ID not found!" + RESET);
            } else {
                FileHandler.rewrite("data/guides.txt", remaining);
            }
        } catch (Exception e) {
            System.out.println(RED_BOLD + "Error removing guide: " + e.getMessage() + RESET);
        }
    }
}
