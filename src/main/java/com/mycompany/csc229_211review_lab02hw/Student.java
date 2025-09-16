package com.mycompany.csc229_211review_lab02hw;

 //It adds a GPA field and implements the abstract methods.

public class Student extends Person {
    private double gpa;
    private String address;

    // matched DriverClass
    public Student(String name, int age) {
        super(name, (short) age);  // Person expects (String, short)
        this.gpa = 0.0;            // default value
        this.address = "";
    }

    // Getter and Setter for GPA
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // abstract methods from Person
    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    // toString to print student info
    @Override
    public String toString() {
        return "Name: " + getName() +
                ", Age: " + getAge() +
                ", GPA: " + gpa;
    }
}
