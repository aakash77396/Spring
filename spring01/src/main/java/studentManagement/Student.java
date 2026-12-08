package studentManagement;

import java.util.List;

public class Student {
	private int studentId;
	private String studentName;
	private List<String> courses;
	
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public void setCourses(List<String> courses) {
		this.courses = courses;
	}
	
	public void displayStudentDetails() {
		System.out.println("Student Id: " + this.studentId);
		System.out.println("Student Name: " + this.studentName + "\n");
		System.out.println("Enrolled Courses: ");
		
		for(String course : courses ) {
			System.out.println(course);
		}
	}
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", courses=" + courses + "]";
	}
	
	
}
