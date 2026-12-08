package employeeSkillManagement;

import java.util.List;

public class Employee {
	private int employeeId;
	private String employeeName;
	private List<String> skills;
	
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	
	public void displayEmployeeDetails() {
		System.out.println("Employee ID: "+this.employeeId);
		System.out.println("Employee Name: "+this.employeeName + "\n");
		System.out.println("Technical Skills:");
		
		for(String skill: skills) {
			System.out.println(skill);
		}
	}
	
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", skills=" + skills + "]";
	}
	
	
}
