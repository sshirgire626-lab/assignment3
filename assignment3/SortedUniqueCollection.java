package assignment3;
import java.util.Scanner;
import java.util.TreeSet;

public class SortedUniqueCollection {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        TreeSet<Integer> numbers = new TreeSet<>();

	        System.out.print("Enter number of integers: ");
	        int n = sc.nextInt();

	        System.out.println("Enter " + n + " integers:");
	        for (int i = 0; i < n; i++) {
	            int num = sc.nextInt();
	            boolean added = numbers.add(num);
	            if (!added) {
	                System.out.println(num + " is a duplicate and won't be added.");
	            }
	        }

	        System.out.println("\nSorted unique elements:");
	        for (int num : numbers) {
	            System.out.print(num + " ");
	        }
	        System.out.println();

	        System.out.print("\nEnter element to search: ");
	        int key = sc.nextInt();

	        // Using predefined search method 'contains' from Collection
	        if (numbers.contains(key)) {
	            System.out.println(key + " found in the collection.");
	        } else {
	            System.out.println(key + " not found in the collection.");
	        }

	        sc.close();
	    }
	}


