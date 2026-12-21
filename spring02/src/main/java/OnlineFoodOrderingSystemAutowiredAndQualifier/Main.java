package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("OnlineFoodOrderingSystemAutowiredAndQualifier/application-context.xml");
		FoodOrderService bean = context.getBean(FoodOrderService.class);
		bean.placeOrder(3000);
	}
}
