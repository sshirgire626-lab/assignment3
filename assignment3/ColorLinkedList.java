package assignment3;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class ColorLinkedList {
	

	    public static void main(String[] args) {
	        // Step 1: Create a LinkedList with initial colors
	        LinkedList<String> colors = new LinkedList<>();
	        colors.add("red");
	        colors.add("blue");
	        colors.add("yellow");
	        colors.add("orange");

	        // i. Display contents using Iterator
	        System.out.println("Contents of the list using Iterator:");
	        Iterator<String> itr = colors.iterator();
	        while (itr.hasNext()) {
	            System.out.println(itr.next());
	        }

	        // ii. Display contents in reverse order using ListIterator
	        System.out.println("\nContents of the list in reverse order using ListIterator:");
	        ListIterator<String> listItr = colors.listIterator(colors.size()); // start at end
	        while (listItr.hasPrevious()) {
	            System.out.println(listItr.previous());
	        }

	        // iii. Create another list and insert elements between blue and yellow
	        LinkedList<String> newColors = new LinkedList<>();
	        newColors.add("pink");
	        newColors.add("green");

	        // Find index of "yellow" to insert before it
	        int indexYellow = colors.indexOf("yellow");
	        if (indexYellow != -1) {
	            colors.addAll(indexYellow, newColors);
	        }

	        System.out.println("\nList after inserting pink and green between blue and yellow:");
	        for (String color : colors) {
	            System.out.println(color);
	        }
	    }
	}


