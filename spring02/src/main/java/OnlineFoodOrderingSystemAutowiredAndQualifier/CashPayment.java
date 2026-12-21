package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("cashPayment")
public class CashPayment implements Payment
{
	public void pay(double amount)
	{
		System.out.println("Cash payment of Rs. " + amount + " completed.");
	}

}
