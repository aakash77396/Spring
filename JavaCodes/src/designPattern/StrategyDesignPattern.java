package designPattern;

public class StrategyDesignPattern 
{
	public static void main(String[] args) 
	{
		Strategy strategy = new Strategy() 
		{
			public double logic(double price) 
			{		
				return 0.9*price;
			}
		};
		new Shop().calculateDiscount(500, strategy);
	}
}

interface Strategy
{
	double logic(double price);
}

class Shop
{
	public void calculateDiscount(double price, Strategy strategy)
	{
		double finalPrice = strategy.logic(price);
		System.out.println("Final Bill : " + (finalPrice));
	}
}