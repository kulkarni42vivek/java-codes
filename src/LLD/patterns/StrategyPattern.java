package LLD.patterns;

import java.math.BigInteger;

interface paymentStrategy{
	public void pay(BigInteger pay);
}

class PaypalPayment implements paymentStrategy{
	public void pay(BigInteger value) {
		System.out.print("paid with paypal");
	}
}

class UPIpayment implements paymentStrategy{
	public void pay(BigInteger value) {
		System.out.print("paid with paypal");
	}
}

class PaymentProcessor {
	paymentStrategy strategy;
	
	public PaymentProcessor(paymentStrategy strategy) {
		this.strategy = strategy;
	}
	
	public void doPayment(BigInteger amout) {
		this.strategy.pay(amout);
	}

	public void setStrategy(paymentStrategy strategy) {
		this.strategy = strategy;
	}
	
	
}


// The Strategy Design Pattern allows you to define multiple algorithms, 
//encapsulate each one in a separate class, and switch between them at runtime.
// changing strategy at runtime
public class StrategyPattern {
	public static void main(String[] args) {
		PaymentProcessor obj = new PaymentProcessor(new UPIpayment());
		obj.doPayment(BigInteger.ONE);
		
		obj.setStrategy(new PaypalPayment());
		obj.doPayment(BigInteger.TEN);
		
	}
}
