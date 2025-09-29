package assignment3;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class NumberSetMenu {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Set<Integer> numbers = new HashSet<>();
	        Random rand = new Random();

	        while (true) {
	            System.out.println("\nMenu:");
	            System.out.println("1. Load (Generate 10 random two-digit integers)");
	            System.out.println("2. Save (Save numbers to number.txt)");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    numbers.clear(); // Clear previous numbers
	                    while (numbers.size() < 10) {
	                        int num = rand.nextInt(90) + 10; // Generates numbers from 10 to 99
	                        numbers.add(num);
	                    }
	                    System.out.println("Generated Numbers:");
	                    for (int num : numbers) {
	                        System.out.print(num + " ");
	                    }
	                    System.out.println();
	                    break;

	                case 2:
	                    if (numbers.isEmpty()) {
	                        System.out.println("No numbers loaded. Please load numbers first.");
	                    } else {
	                        try (FileWriter fw = new FileWriter("number.txt")) {
	                            for (int num : numbers) {
	                                fw.write(num + "\n");
	                            }
	                            System.out.println("Numbers saved to number.txt successfully.");
	                        } catch (IOException e) {
	                            System.out.println("Error writing to file: " + e.getMessage());
	                        }
	                    }
	                    break;

	                case 3:
	                    System.out.println("Exiting program.");
	                    sc.close();
	                    System.exit(0);
	                    break;

	                default:
	                    System.out.println("Invalid choice! Please try again.");
	            }
	        }
	    }
	}


