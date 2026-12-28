package com.nit.day27;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Component
@PropertySource("classpath:com/nit/day27/application.properties")
public class Rocket {

	 @Value("${rocketFuelCapacity}")
	 int rocketFuelCapacity;
	 @Value("${rocketCompanyName}")
	 String rocketCompanyName;
	 @Value("${rocketSignalOn}")
	 boolean rocketSignalOn;
	 
	 @Autowired
	 public Launcher launcher;
	 
	 @Autowired
	 private Fuel fuel;
	 
	 static {
		  System.out.println("Rocket class loaded!");
	 }
	 
	 public Rocket() {
		  System.out.println("Rocket class object created");
	 }
	 
	 
	 public void ignitie() {
		  int number=launcher.countDown();
		  
		  if (fuel.getFuelQuantity() <= 10000) 
		  {
		        System.out.println("Rocket launch failed: Insufficient fuel");
		        return;
		   }
		  
		  if(number>0) {
			    for(int i=1;i<=number;i++) {
			    	
			    	 System.out.println("\u001B[33m"+"CountDown starts :"+i+"\u001B[0m");
			    	 
			    	 try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			    }
		  }
		  else {
			 System.out.println("Some failure seems to be");  
			 System.exit(0);
		  }
		  
		  System.out.println("\u001B[34m"+"Rocket Launched!"+"\u001B[0m");
		 
	 }
	 
	 
}
