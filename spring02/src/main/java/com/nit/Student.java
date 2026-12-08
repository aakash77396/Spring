package com.nit;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class Student {
	private int studentId;
	private String studentName;
	private Set<String> subjects;
	private List<String> skills;
	private Map<String, Integer> subjectMarks;
	private String[] hobbies;
	
	public void displayStudentDetails(){
		System.out.println("Student ID: "+ this.studentId);
		System.out.println("Student Name: "+ this.studentName);
		
		System.out.println("\nSubjects:");
		for(String sub: subjects) {
			System.out.println(sub);
		}
		
		System.out.println("\nSkills:");
		for(String skill: skills) {
			System.out.println(skill);
		}
		
		System.out.println("\nSubject Marks:");
		subjectMarks.forEach((key,val)->System.out.println(key + " = " + val));
		
		
		
		System.out.println("\nHobbies:");
		for(String hobbie: hobbies) {
			System.out.println(hobbie);
		}
	}
	
	public Student(int studentId, String studentName) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
	}

	public Set<String> getSubjects() {
		return subjects;
	}

	public void setSubjects(Set<String> subjects) {
		this.subjects = subjects;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	public Map<String, Integer> getSubjectMarks() {
		return subjectMarks;
	}

	public void setSubjectMarks(Map<String, Integer> subjectMarks) {
		this.subjectMarks = subjectMarks;
	}

	public String[] getHobbies() {
		return hobbies;
	}

	public void setHobbies(String[] hobbies) {
		this.hobbies = hobbies;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", subjects=" + subjects
				+ ", skills=" + skills + ", subjectMarks=" + subjectMarks + ", hobbies=" + Arrays.toString(hobbies)
				+ "]";
	}
	
	
	
}
