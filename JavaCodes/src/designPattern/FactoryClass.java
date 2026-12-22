package designPattern;

public class FactoryClass {
	public static void main(String[] args) {
		Payment p = Factories.PaymentFactory.getInstance("Credit Card");
		p.pay(2000);
				
		
	}
}

interface Payment
{
	void pay(double amount);
}

class UPIPayment implements Payment
{
	public void pay(double amount)
	{
		System.out.println("Payment of " + amount + " is done via UPI");
	}
}

class CreditCardPayment implements Payment
{
	public void pay(double amount)
	{
		System.out.println("Payment of " + amount + " is done via Credit Card");
	}
}

class DebitCardPayment implements Payment
{
	public void pay(double amount)
	{
		System.out.println("Payment of " + amount + " is done via Debit Card");
	}
}

class Factories
{
	public static class PaymentFactory
	{
		public static Payment getInstance(String type)
		{
			if(type.equalsIgnoreCase("UPI"))
			{
				return new UPIPayment();
			}else if(type.equalsIgnoreCase("Credit Card"))
			{
				return new CreditCardPayment();
			}else if(type.equalsIgnoreCase("Debit Card"))
			{
				return new DebitCardPayment();
			}else
			{
				System.out.println("Enter valid input");
				return null;
			}
		}
	}
}