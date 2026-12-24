package PropertySourceLoading;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("PropertySourceLoading");
		EmployeeConfiguration bean = context.getBean(EmployeeConfiguration.class);
		System.out.println(bean);
	}
}
