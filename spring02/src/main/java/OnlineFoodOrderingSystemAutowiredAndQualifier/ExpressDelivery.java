package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("express")
public class ExpressDelivery implements Delivery
{
	public void deliverOrder()
	{
		System.out.println("Order dispatched using Express Delivery.");
	}
}
