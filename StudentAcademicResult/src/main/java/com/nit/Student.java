package com.nit;

public class Student {
	private String name;
	private int rollNum;
	private int math_Marks,science_Marks,english_Marks,PHE_Marks,nativLang_Marks;
	private Address address;
	
	private int average;
	private String grade;
	private int total;
	
	public int findTotal() {
		total = math_Marks + science_Marks + english_Marks + PHE_Marks + nativLang_Marks;
		return total;
	}
	
	public int findAverage() {
		average = findTotal()/5;
		return average;
	}
	
	public String findGrade() {
		if((this.total >=180) && (this.average>=90 && this.average<=100)) {
			this.grade = "A+";
		}else if((this.total >=180) && (this.average>=70 && this.average<=89)) {
			this.grade = "A";
		}else if((this.total >=180) && (this.average>=60 && this.average<=69)) {
			this.grade = "B";
		}else if((this.total >=180) && (this.average<60)) {
			this.grade = "C";
		}else if(this.total <180) {
			System.out.println("Student fail");
			this.grade = "";
		}
		
		return this.grade;
	}
	
	public void printDetail() {
		System.out.println("name: " + this.name);
		System.out.println("Roll no.: " + this.rollNum);
		System.out.println("Math: " + this.math_Marks + ", Science: " + this.science_Marks + ", Eng: "+ this.english_Marks + ", PHE: " + this.PHE_Marks + ", Native: " + this.nativLang_Marks);
		System.out.println("Total: " + this.total);
		System.out.println("Average: " + this.average);
		System.out.println("Grade: " + this.grade);
		System.out.println("Address: " + this.address);
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRollNum() {
		return rollNum;
	}
	public void setRollNum(int rollNum) {
		this.rollNum = rollNum;
	}
	public int getMath_Marks() {
		return math_Marks;
	}
	public void setMath_Marks(int math_Marks) {
		this.math_Marks = math_Marks;
	}
	public int getScience_Marks() {
		return science_Marks;
	}
	public void setScience_Marks(int science_Marks) {
		this.science_Marks = science_Marks;
	}
	public int getEnglish_Marks() {
		return english_Marks;
	}
	public void setEnglish_Marks(int english_Marks) {
		this.english_Marks = english_Marks;
	}
	public int getPHE_Marks() {
		return PHE_Marks;
	}
	public void setPHE_Marks(int pHE_Marks) {
		PHE_Marks = pHE_Marks;
	}
	public int getNativLang_Marks() {
		return nativLang_Marks;
	}
	public void setNativLang_Marks(int nativLang_Marks) {
		this.nativLang_Marks = nativLang_Marks;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public int getAverage() {
		return average;
	}
	public void setAverage(int average) {
		this.average = average;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", rollNum=" + rollNum + ", math_Marks=" + math_Marks + ", science_Marks="
				+ science_Marks + ", english_Marks=" + english_Marks + ", PHE_Marks=" + PHE_Marks + ", nativLang_Marks="
				+ nativLang_Marks + ", address=" + address + ", average=" + average + ", grade=" + grade + ", total="
				+ total + "]";
	}
	
	
	
	
	
	
	
}
