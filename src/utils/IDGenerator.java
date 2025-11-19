package utils;

import java.io.*;
import java.util.*;
import java.time.*;                  
import java.time.format.*; 
public class IDGenerator {
      public static String generate(String prefix, String filePath) {
        try {
            List<String> lines = FileHandler.read(filePath);
            int count = 0;
            for (String l : lines) {
                if (!l.trim().isEmpty()) {
                    count++;
                }
            }
            return prefix + (count + 1);
        } catch (Exception e) {
            return prefix + "1";
        }
    }
}