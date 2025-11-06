package questions;

import java.util.Scanner;

public class Pattern {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the number of rows (n): ");
	        int numRows = scanner.nextInt();

	        // Outer loop for the number of rows
	        for (int i = 1; i <= numRows; i++) {
	            // Inner loop to print stars
	            // The number of stars in row 'i' is 2*i - 1
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                System.out.print("*");
	            }
	            // Move to the next line after printing stars for the current row
	            System.out.println();
	        }

	        scanner.close();
	    
	}
	}

