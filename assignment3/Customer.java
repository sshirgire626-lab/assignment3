package assignment3;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;


public class Customer {
	
	    int c_id;
	    String cname;
	    String address;
	    String mobile_no;

	    public Customer(int c_id, String cname, String address, String mobile_no) {
	        this.c_id = c_id;
	        this.cname = cname;
	        this.address = address;
	        this.mobile_no = mobile_no;
	    }
	

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String filename = "customers.dat";

	        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filename))) {
	            System.out.print("Enter number of customers: ");
	            int n = sc.nextInt();
	            sc.nextLine(); // consume newline

	            // Write number of customers first (so we know how many to read later)
	            dos.writeInt(n);

	            for (int i = 0; i < n; i++) {
	                System.out.println("\nEnter details for customer " + (i + 1) + ":");

	                System.out.print("Customer ID: ");
	                int c_id = sc.nextInt();
	                sc.nextLine(); // consume newline

	                System.out.print("Customer Name: ");
	                String cname = sc.nextLine();

	                System.out.print("Address: ");
	                String address = sc.nextLine();

	                System.out.print("Mobile No: ");
	                String mobile_no = sc.nextLine();

	                // Write data to file
	                dos.writeInt(c_id);
	                dos.writeUTF(cname);
	                dos.writeUTF(address);
	                dos.writeUTF(mobile_no);
	            }
	            System.out.println("\nCustomer data written to file successfully.");
	        } catch (IOException e) {
	            System.out.println("Error writing to file: " + e.getMessage());
	        }

	        // Read and display data from file
	        try (DataInputStream dis = new DataInputStream(new FileInputStream(filename))) {
	            int n = dis.readInt();  // read number of customers
	            System.out.println("\nReading customer details from file:");
	            for (int i = 0; i < n; i++) {
	                int c_id = dis.readInt();
	                String cname = dis.readUTF();
	                String address = dis.readUTF();
	                String mobile_no = dis.readUTF();

	                System.out.println("\nCustomer " + (i + 1) + ":");
	                System.out.println("ID: " + c_id);
	                System.out.println("Name: " + cname);
	                System.out.println("Address: " + address);
	                System.out.println("Mobile No: " + mobile_no);
	            }
	        } catch (IOException e) {
	            System.out.println("Error reading from file: " + e.getMessage());
	        }

	        sc.close();
	    }
	}



