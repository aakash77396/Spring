package VehicleEngineSystemAutowiredAndQualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Vehicle {
	
	@Autowired
	@Qualifier("petrol")
	Engine engine;					// Field Injection
	
	public void startVehicle()
	{
		engine.start();
		System.out.println("Vehicle Started Successfully.");
	}
	
}
