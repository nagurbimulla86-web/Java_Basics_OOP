
import java.io.*;

public class FileHandlingDemo {

    public static void main(String[] args) {

        String fileName = "sample.txt";

        // 1. Write data using FileWriter
        try {
            FileWriter writer = new FileWriter(fileName);

            writer.write("Welcome to Java File Handling!\n");
            writer.write("This is Task 4 of Alfido Tech.\n");
            writer.write("Learning FileReader and FileWriter.");

            writer.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        // 2. Read data using FileReader
        try {
            FileReader reader = new FileReader(fileName);

            int character;

            System.out.println("\nFile Content:");

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

            reader.close();

            System.out.println("\n\nData read successfully!");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        System.out.println("\nProgram completed successfully!");
    }
}
