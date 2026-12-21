package NotificationSystemAutowiredAndQualifier;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("NotificationSystemAutowiredAndQualifier/application-context.xml");
		NotificationService bean = context.getBean(NotificationService.class);
		bean.notifyUser("Your order has been confirmed.");
	}
}
