package com.mycompany.csc229_211review_lab02hw;
import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class DriverClass {
	
	public static void main(String[] args) {

		// Create a new student object
		// The "short" cast is required on the age because it doesn't understand that it's a short be default
		Student std1= new Student("James", (short) 20);

		// Create a Scanner object and use it to get the user's GPA
		Scanner input = new Scanner(System.in);
		System.out.println("Enter your GPA: ");
		Double stdGPA = input.nextDouble();
		std1.setGPA(stdGPA);

		// Output the collected information about the student
		System.out.println(std1.toString());
		input.close();


		// Instructions:

		// ToDo 5: Fix the error

		// ToDo 6: Fix the constructor of Student class

		// ToDo 7: Add a toString method for Student class

		// ToDo 8: Set the gpa of the student using the scanner and user
		// 			input and then print the output.

		// ToDo 9: add comments and explain your code

		// ToDo 10: submit using a pull request.
	}

}