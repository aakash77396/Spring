package musicplayer;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("musicplayer/application-context.xml");
		MusicPlayer bean =  context.getBean("music",MusicPlayer.class);
		System.out.println(bean);
		context.close();
	}
}
