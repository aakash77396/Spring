package VehicleEngineSystemAutowiredAndQualifier;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("VehicleEngineSystemAutowiredAndQualifier/application-context.xml");
		Vehicle bean = context.getBean(Vehicle.class);
		bean.startVehicle();
	}
}
