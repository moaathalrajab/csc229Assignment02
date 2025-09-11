package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author MoaathAlrajab
 */
public abstract class Person {

	// must be protected so that child classes can access these variables
	protected String name;
	protected String address;
	protected short age;
	
	// constructor that takes only two paras
	public Person(String name, short age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	// Why is these methods here if we're not asked to use them?
	public abstract String getAddress();
	
	public abstract void setAddress(String address);
	
	
	public short getAge() {
		return age;
	}
	
	public void setAge(short age) {
		this.age = age;
	}
	
}
