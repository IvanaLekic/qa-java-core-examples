package polymorphism;

public class Test {

	public static void main(String[] args) {
		Car car = new Car("BMW");
		Truck truck = new Truck("FAP");
		
		Toll toll = new Toll();
		double price = toll.payment(car);
		
		price += toll.payment(truck);

		System.out.println("Price to pay: " + price);
	}

}
