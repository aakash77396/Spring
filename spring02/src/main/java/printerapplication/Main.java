package printerapplication;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("printerapplication/applicationContext.xml");
		Printer bean = context.getBean("printer",Printer.class);
		bean.printDocument();
		context.close();
	}
}
