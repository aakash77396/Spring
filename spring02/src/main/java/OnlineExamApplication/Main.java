package OnlineExamApplication;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("OnlineExamApplication/applicationContext.xml");
		OnlineExam bean = context.getBean("onlineExam",OnlineExam.class);
		bean.startExam();
		context.close();
	}
}
