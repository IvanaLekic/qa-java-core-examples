package polymorphism;

public class Toll {
	
	public double payment(Vehicle v) {
		// pozivamo metodu iz interface-a, koja je override-ovana
		// u klasama koje implementiraju taj interface
		return v.payFreewayToll();
	}
	
}
