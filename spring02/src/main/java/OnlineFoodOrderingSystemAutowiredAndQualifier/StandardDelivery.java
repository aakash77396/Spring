package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("standard")
public class StandardDelivery implements Delivery
{
	public void deliverOrder()
	{
		System.out.println("Order dispatched using Standard Delivery.");
	}
}
