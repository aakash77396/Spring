package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("pizza")
public class Pizza implements Food
{
	public void prepareFood()
	{
		System.out.println("Pizza is being prepared.");
	}
}
