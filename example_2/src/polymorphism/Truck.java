package polymorphism;

public class Truck implements Vehicle {

	public Truck(String name) {
	}

	@Override
	public double payFreewayToll() {
		return 1000;
	}

}
