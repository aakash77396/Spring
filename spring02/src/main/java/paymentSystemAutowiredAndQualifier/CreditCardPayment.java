package paymentSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

@Component("cc")
public class CreditCardPayment implements Payment
{
	public void makePayment(double amount)
	{
		System.out.println("Payment of Rs. " + amount + " completed using Credit Card.");
	}
}
