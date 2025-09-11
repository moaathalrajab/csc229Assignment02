package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Person {

    double GPA;

    public Student(String name, short age) {
        super(name, age);
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setGPA(double GPA){
        this.GPA = GPA;
    }

    public double getGPA(){
        return GPA;
    }

    @Override
    public String toString() {
        return "Name: " + getName() +
                "\nAge: " + getAge() +
                "\nGPA: " + getGPA() +
                "\nAddress: " + getAddress();
    }

    // Instructions:

    // ToDo 1: Make this class a child of Person

	// ToDo 2: Fix the resulting errors

	// ToDo 3: Add a field for GPA and create setter and getter

	// ToDo 4: Add comments to your code

}