package utils;

import java.io.*;
import java.util.*;
import java.time.*;                  
import java.time.format.*; 

public class FileHandler {
   public static void ensureFiles() {
        String[] files = {
                "data/packages.txt",
                "data/guides.txt",
                "data/customers.txt",
                "data/bookings.txt",
                "data/payments.txt",
                "data/refunds.txt"
        };

        File folder = new File("data");
        if (!folder.exists()) {
            folder.mkdir();
        }

        for (String f : files) {
            try {
                File file = new File(f);
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (IOException e) {
                System.out.println("Error creating file: " + f);
            }
        }
    }

   public static void write(String filePath, String content) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(content);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + filePath);
        }
    }

  public  static List<String> read(String filePath) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + filePath);
        }
        return lines;
    }

   public static void rewrite(String filePath, List<String> lines) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error rewriting file: " + filePath);
        }
    }
}