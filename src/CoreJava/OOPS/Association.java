package CoreJava.OOPS;

class Car {
	String model;

	Car(String model) {
		this.model = model;
	}

	void drive() {
		System.out.println("Driving a " + model);
	}
}

class Person1 {
	String name;
	// Association: A Person "has a" Car.
	Car car;

	Person1(String name, Car car) {
		this.name = name;
		this.car = car;
	}

	void goForDrive() {
		System.out.println(name + " is going for a drive.");
		car.drive();
	}
}

public class Association {
	public static void main(String[] args) {
		// association ->> how entities are associated ? one to one , many to one , one
		// to many , many to many
		// aggregation ->> has A - relation , it is one way relationship
		// aggregation ->> it is weak association , here one class has instance of other
		// class
		// Composition -->> is a type of association meaning one class “contains”
		// another “part-of”

	}
}
