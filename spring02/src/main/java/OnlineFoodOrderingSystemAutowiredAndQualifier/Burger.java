package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("burger")
public class Burger implements Food
{
	public void prepareFood()
	{
		System.out.println("Burger is being prepared.");
	}
}
