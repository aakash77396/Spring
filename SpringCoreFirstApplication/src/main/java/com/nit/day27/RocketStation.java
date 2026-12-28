package com.nit.day27;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class RocketStation {
public static void main(String[] args) {
	ApplicationContext context=
			new AnnotationConfigApplicationContext
			                (LauncherConfiguration.class);
	
	 Rocket bean = context.getBean(Rocket.class);
	 
	 bean.ignitie();
}
}
