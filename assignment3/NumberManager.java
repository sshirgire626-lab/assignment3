package assignment3;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class NumberManager {
	
	    private static int[] numbers = new int[10];
	    private static boolean isLoaded = false;

	    // Generate 10 random two-digit integers
	    public static void loadNumbers() {
	        Random rand = new Random();
	        for (int i = 0; i < numbers.length; i++) {
	            numbers[i] = rand.nextInt(90) + 10; // random number between 10 and 99
	        }
	        isLoaded = true;
	        System.out.println("Numbers loaded:");
	        displayNumbers();
	    }

	    // Display the numbers
	    public static void displayNumbers() {
	        for (int num : numbers) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	    }

	    // Save numbers to a file "number.txt"
	    public static void saveNumbers() {
	        if (!isLoaded) {
	            System.out.println("No numbers loaded. Please load numbers first.");
	            return;
	        }

	        try (BufferedWriter writer = new BufferedWriter(new FileWriter("number.txt"))) {
	            for (int num : numbers) {
	                writer.write(num + "\n");
	            }
	            System.out.println("Numbers saved to number.txt");
	        } catch (IOException e) {
	            System.out.println("Error writing to file: " + e.getMessage());
	        }
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("\nMenu:");
	            System.out.println("1. Load");
	            System.out.println("2. Save");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");

	            while (!scanner.hasNextInt()) {
	                System.out.print("Please enter a valid integer choice: ");
	                scanner.next();
	            }
	            choice = scanner.nextInt();

	            switch (choice) {
	                case 1:
	                    loadNumbers();
	                    break;
	                case 2:
	                    saveNumbers();
	                    break;
	                case 3:
	                    System.out.println("Exiting program.");
	                    break;
	                default:
	                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
	            }
	        } while (choice != 3);

	        scanner.close();
	    }
	}



