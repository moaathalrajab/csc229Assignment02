package com.mycompany.csc229_211review_lab02hw;

import java.util.Scanner;
/**
 *
 * @author MoaathAlrajab
 */
public class DriverClass {
	
	public static void main(String[] args) {
		
		Student std1= new Student("James", (short) 20); // Create a Student object using the constructor

		try( Scanner sc = new Scanner(System.in);){ // Create a Scanner object to read input from the user

			System.out.println("Enter the GPA of the student (0.0 - 4.0): "); // Prints the message to the user
			double gpa = sc.nextDouble(); // Ask the User to input a double value
			std1.setGpa(gpa); // sets the input to std1 gpa using the setter method
		}
		
		System.out.println(std1); // prints the student information using the toString method
		
	}

}