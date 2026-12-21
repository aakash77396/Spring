package paymentSystemAutowiredAndQualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Component
@Data
public class PaymentService 
{
	Payment payment;

	@Autowired
	@Qualifier("upi")
	public void setPayment(Payment payment)  // Setter Injection
	{
		this.payment = payment;
	}
	
	public void processPayment(double amount)
	{
		payment.makePayment(amount);
	}
}
