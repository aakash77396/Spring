package paymentSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("upi")
public class UPIPayment implements Payment
{
	public void makePayment(double amount)
	{
		System.out.println("Payment of Rs. " + amount + " completed using UPI.");
	}
}
