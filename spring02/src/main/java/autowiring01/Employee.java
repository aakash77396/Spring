package autowiring01;

public class Employee {
	public int employeeId;
	public String employeeName;
	public Department department;
	public Courses courses;
	
	
	public void displayEmployeeDetails() {
		System.out.println("Employee ID: "+ this.employeeId);
		System.out.println("Employee Name: "+ this.employeeName);
		System.out.println("Department: "+ this.department);
		System.out.println("Courses: "+ this.courses);
		
	}
	
	


	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}


	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}


	public void setDepartment(Department department) {
		this.department = department;
	}

	public void setCourses(Courses courses) {
		this.courses = courses;
	}




	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", department=" + department
				+ ", courses=" + courses + "]";
	}
	
	
	
	
}
