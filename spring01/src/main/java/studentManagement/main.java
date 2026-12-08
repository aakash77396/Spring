package studentManagement;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("studentManagement/application-context.xml");
		Student bean = context.getBean("student",Student.class);
		
		bean.displayStudentDetails();
	}
}
