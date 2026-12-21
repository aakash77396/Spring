package paymentSystemAutowiredAndQualifier;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("paymentSystemAutowiredAndQualifier/application-context.xml");
		PaymentService bean = context.getBean(PaymentService.class);
		bean.processPayment(2000);
	}
}
