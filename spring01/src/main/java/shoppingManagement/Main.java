package shoppingManagement;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("shoppingManagement/application-context.xml");
		Customer bean = context.getBean("customer", Customer.class);
		
		bean.displayCustomerDetails();
	}
}
