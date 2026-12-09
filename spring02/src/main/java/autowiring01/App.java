package autowiring01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("autowiring01/application-context.xml");
		Employee bean= context.getBean("employee",Employee.class);
//		bean.displayEmployeeDetails();
		
		System.out.println(bean);
		
	}
}
