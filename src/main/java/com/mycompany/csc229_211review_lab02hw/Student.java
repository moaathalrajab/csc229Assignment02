package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Person {
	// Attributes of Student class
	private double gpa;
	private String address;
	
	// Constructor for Student class (also call the super constructor)
	public Student(String name, short age) {
		super(name, age);
		gpa = 0.0;
	
	}
	// Getters and Setters for gpa
	public double getGpa() {
		return gpa;
	}
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	// Getters and Setters for address (implement abstract methods)
	@Override
	public String getAddress() {
		return address;
	}
	@Override
	public void setAddress(String address) {
		this.address = address;
	}

	// ToString method for Student class
	public String toString() {
		return "Student Name: " + getName() + ", Age: " + getAge() + ", GPA: " + getAge() + ", Address: " + getAddress();
	}
	

}