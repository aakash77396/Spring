package shoppingManagement;

import java.util.List;
import java.util.Set;

public class Customer {
	private int customerId;
	private String customerName;
	private List<String> products;
	private Set<String> paymentMethods;
	
	public Customer(int customerId, String customerName, List<String> products, Set<String> paymentMethods) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.products = products;
		this.paymentMethods = paymentMethods;
	}
	
	public void displayCustomerDetails() {
		System.out.println("Customer ID: "+this.customerId);
		System.out.println("Customer Name: "+this.customerName + "\n");
		System.out.println("Ordered Products:");
		
		for(String product: products) {
			System.out.println(product);
		}
		
		System.out.println("\nPayment Methods:");
		for(String payment: paymentMethods) {
			System.out.println(payment);
		}
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", products=" + products
				+ ", paymentMethods=" + paymentMethods + "]";
	}
	
	
	
}
