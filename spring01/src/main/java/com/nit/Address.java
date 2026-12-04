package com.nit;

public class Address {
	private String location;
	private int pincode;
	
	static {
		System.out.println("Address class loaded!!\n");
	}
	
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	
	@Override
	public String toString() {
		return "Address [location=" + location + ", pincode=" + pincode + "]";
	}
	
	
	public Address() {
		super();
		// TODO Auto-generated constructor stub
		System.out.println("Address class Object created!!\n");
	}
	
	public Address(String location, int pincode) {
		super();
		this.location = location;
		this.pincode = pincode;
		System.out.println("Address class Object created!!\n");
	}
	
	
	
}
