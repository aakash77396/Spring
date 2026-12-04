package com.nit;

public class Student {
	private String name;
	private int id;
	private int age;
	private Address address;
	
	static {
		System.out.println("Student class loaded!!\n");
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", age=" + age + ", address=" + address + "]";
	}
	
	
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
		System.out.println("Student class Object created!!\n");
	}
	
	public Student(String name, int id, int age, Address address) {
		super();
		this.name = name;
		this.id = id;
		this.age = age;
		this.address = address;
		System.out.println("Address class Object created!!\n");
	}
	
	
	
}
