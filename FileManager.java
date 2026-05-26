package storage;

import java.io.*;
import java.util.Scanner;

public class FileManager {

    private static final String FILE_NAME = "passwords.txt";

    // SAVE
    public static void savePassword(String label, String password) {
        try (FileWriter w = new FileWriter(FILE_NAME, true)) {
            w.write(label + " : " + password + "\n");
        } catch (Exception e) {}
    }

    // VIEW
    public static String viewAsString() {
        StringBuilder sb = new StringBuilder();

        try (Scanner sc = new Scanner(new File(FILE_NAME))) {
            while (sc.hasNextLine()) {
                sb.append(sc.nextLine()).append("\n");
            }
        } catch (Exception e) {
            return "No data";
        }

        return sb.toString();
    }

    // SEARCH
    public static String searchAsString(String key) {

    StringBuilder sb = new StringBuilder();

    try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(FILE_NAME))) {

        while (sc.hasNextLine()) {
            String line = sc.nextLine();

            if (line.toLowerCase().contains(key.toLowerCase())) {
                sb.append(line).append("\n");
            }
        }

    } catch (Exception e) {
        return "Error reading file";
    }

    return sb.length() == 0 ? "Not found" : sb.toString();
}

    // DELETE
    public static void deletePassword(String key) {

        File file = new File(FILE_NAME);
        StringBuilder sb = new StringBuilder();

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                if (!line.toLowerCase().contains(key.toLowerCase())) {
                    sb.append(line).append("\n");
                }
            }

        } catch (Exception e) {
            return;
        }

        try (FileWriter w = new FileWriter(file, false)) {
            w.write(sb.toString());
        } catch (Exception e) {}
    }
}