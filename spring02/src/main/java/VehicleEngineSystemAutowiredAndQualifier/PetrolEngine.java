package VehicleEngineSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("petrol")
public class PetrolEngine implements Engine
{
	public void start()
	{
		System.out.println("Petrol Engine Started");
	}
}
