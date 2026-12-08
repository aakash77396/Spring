package employeeSkillManagement;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("employeeSkillManagement/application-context.xml");
		Employee bean = context.getBean("employee",Employee.class);
		bean.displayEmployeeDetails();
	}
}
