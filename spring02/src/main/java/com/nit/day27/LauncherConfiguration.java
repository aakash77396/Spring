package com.nit.day27;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

@Configuration
@ComponentScan(basePackages = "com.nit.day27")
@PropertySource("classpath:com/nit/day27/LauncherData.properties")
@PropertySource("classpath:com/nit/day27/fuel.properties")
public class LauncherConfiguration {
	
	@Autowired
	private Environment environment;

	 static {
		 System.out.println("Laucher configuration class loaded!"); 
	 }
	 
	 public LauncherConfiguration() {
		System.out.println("Launcher configuration Object created!!");
	}
	 
	@Bean
	public Launcher launcher() {
		 Launcher launcher=new Launcher();
		  launcher.setLaunchArea(environment.getProperty("area"));
		  launcher.setLaunchSignal(Boolean.parseBoolean(
				   environment.getProperty("signal")));
		  launcher.setLaunchingCountdown(Integer.parseInt(
				  environment.getProperty("countdown")));
		 
		 return launcher;
	}
	
	@Bean
	public Fuel fuel() {
		Fuel fuel = new Fuel();
		fuel.setFuelType(environment.getProperty("fuelType"));
		fuel.setFuelQuantity(Double.parseDouble(environment.getProperty("fuelQuantity")));
		
		return fuel;
	}
	

}
