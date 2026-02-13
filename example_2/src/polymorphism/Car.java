package polymorphism;

public class Car implements Vehicle {
	
	public Car() {
		System.out.println("Car constructor");
	}

	public Car(String s) {
		System.out.println("Car constructor with name: " + s);
	}

	@Override
	public double payFreewayToll() {
		return 240;
	}

}
