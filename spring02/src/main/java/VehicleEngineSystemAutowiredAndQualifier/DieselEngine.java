package VehicleEngineSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("diesel")
public class DieselEngine implements Engine 
{
	public void start()
	{
		System.out.println("Diesel Engine Started");
	}
}
