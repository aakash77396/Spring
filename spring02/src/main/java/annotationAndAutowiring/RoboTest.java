package annotationAndAutowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class RoboTest {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("annotationAndAutowiring/application-context.xml");
		Robo bean = context.getBean("robo",Robo.class);
		System.out.println(bean);
	}
}
