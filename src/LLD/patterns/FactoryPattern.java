package LLD.patterns;

// WRONG CODE FIRST 
interface Payment{
	public void doPayment();
}

class UpiPayment implements Payment{
	@Override
	public void doPayment() {
		System.out.println("UPI");
	}
}

class CardPayment implements Payment{
	@Override
	public void doPayment() {
		System.out.println("CARD");
	}
}

class PaymentClient {
	Payment obj = null ;
	
	PaymentClient(String paymentType){
		if(paymentType.equals("UPI")) {
			obj = new UpiPayment();
		}
		else if(paymentType.equals("CARD")) {
			obj = new CardPayment();
		}
		else {
			obj = null;
		}
	}
	
	public Payment getPayment() {
		return obj;
	}
}

// ----------------------------- CORRECTED CODE 

// PRODUCT INTERFACE
interface Vehicle{
	public void drive();
}
// PRODUCT CONCREATE IMPLEMENTATION
class Bike implements Vehicle{
	public void drive() {
		System.out.println("BIKE");
	}
}
//PRODUCT CONCREATE IMPLEMENTATION
class FourWheeler implements Vehicle{
	public void drive() {
		System.out.println("FOUR WHEELER");
	}
}

// FACTORY
interface Factory{
	Vehicle createVehicle();
}

// FACTORY CONCREATE
class BikeFactory implements Factory{
	public Vehicle createVehicle() {
		return new Bike();
	}
}

//FACTORY CONCREATE
class FourWheelerFactory implements Factory{
	public Vehicle createVehicle() {
		return new FourWheeler();
	}
}


// CLIENT FOR CREATING OBJECTS
class Client{
	
	public Vehicle getVehicle(Factory factory) {
		return factory.createVehicle();
				
	}
}

public class FactoryPattern {
	public static void main(String[] args) {
		Client obj  = new Client();
		Bike obj2 = (Bike) obj.getVehicle(new BikeFactory());
		obj2.drive();
	}
}
