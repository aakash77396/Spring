package com.nit;

public class Address {
	private String houseNumber;
	private String street;
	private String city;
	private String state;
	private int pinCode;
	
	public Address(String houseNumber, String street, String city, String state, int pinCode) {
		super();
		this.houseNumber = houseNumber;
		this.street = street;
		this.city = city;
		this.state = state;
		this.pinCode = pinCode;
	}
	
	

	public String getHouseNumber() {
		return houseNumber;
	}



	public String getStreet() {
		return street;
	}



	public String getCity() {
		return city;
	}



	public String getState() {
		return state;
	}



	public int getPinCode() {
		return pinCode;
	}



	@Override
	public String toString() {
		return "Address [houseNumber=" + houseNumber + ", street=" + street + ", city=" + city + ", state=" + state
				+ ", pinCode=" + pinCode + "]";
	}
	
	
}
