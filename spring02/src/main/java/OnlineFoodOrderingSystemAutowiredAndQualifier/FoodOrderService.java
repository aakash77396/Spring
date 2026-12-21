package OnlineFoodOrderingSystemAutowiredAndQualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FoodOrderService {
	Food food ;
	Payment payment;
	
	@Autowired
	@Qualifier("express")
	Delivery delivery;			// Field Injection 
	
	@Autowired
	public FoodOrderService(
			@Qualifier("burger")
			Food food)			// Constructor Injection
	{
		super();
		this.food = food;
	}

	@Autowired
	@Qualifier("cashPayment")
	public void setPayment(Payment payment) {
		this.payment = payment;		// Setter Injection 
	}
	
	public void placeOrder(double amount)
	{
		food.prepareFood();
		payment.pay(amount);
		delivery.deliverOrder();
		System.out.println("Order placed successfully.");
	}
	
}
