package overriding;

//Java Program koji ilusttruje Java Method Overriding  

//Kreiranje roditeljske klase  
class Vehicle {

//definisanje metode  
	void run() {
		System.out.println("Vehicle is running");
	}
	
	void stop() {
		System.out.println("Vehicle STOP");
	}
}

//Kreiranje child klase  
class Bike extends Vehicle {

//definisanje iste metode kao u roditeljskoj klasi  
	@Override
	void run() {
		System.out.println("Bike is running safely");
	}
}

public class Overriding {
	public static void main(String args[]) {
		Vehicle vehicle = new Vehicle();
		Bike bike = new Bike();
		
		vehicle.run();
		vehicle.stop();
		bike.run();
		bike.stop();
	}
}
