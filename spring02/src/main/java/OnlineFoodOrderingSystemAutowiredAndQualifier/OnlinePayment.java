package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("onlinePayment")
public class OnlinePayment implements Payment
{
	public void pay(double amount)
	{
		System.out.println("Online payment of Rs. " + amount + " completed.");
	}
}
