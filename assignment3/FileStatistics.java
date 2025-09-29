package assignment3;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileStatistics {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter file path: ");
	        String filePath = sc.nextLine();

	        int charCount = 0;
	        int lineCount = 0;
	        int wordCount = 0;

	        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
	            String line;

	            while ((line = br.readLine()) != null) {
	                lineCount++;

	                // Count characters in this line (including spaces)
	                charCount += line.length();

	                // Split line into words based on spaces (and tabs, multiple spaces)
	                String[] words = line.trim().split("\\s+");
	                
	                // Handle empty lines (split on empty string will give 1 element)
	                if (!line.trim().isEmpty()) {
	                    wordCount += words.length;
	                }
	            }

	            System.out.println("Number of characters: " + charCount);
	            System.out.println("Number of lines: " + lineCount);
	            System.out.println("Number of words: " + wordCount);

	        } catch (IOException e) {
	            System.out.println("Error reading the file: " + e.getMessage());
	        }

	        sc.close();
	    }
	}



