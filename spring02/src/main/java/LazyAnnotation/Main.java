package LazyAnnotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("LazyAnnotation");
		Student bean = context.getBean(Student.class);
		System.out.println(bean);
	}
}
