package demo.model;

import java.util.Date;

/*
 * This class inheretance Product and adds new attributes and methods
 */
public class Car extends Product {

	private String fuel;
	private String ecoType;

	public Car(String name, String barcode, Date date, String fuel, String ecoType) {
		super(name, barcode, date);
		this.fuel = fuel;
		this.ecoType = ecoType;
	}

	public String getFuel() {
		return fuel;
	}

	public void setFuel(String fuel) {
		this.fuel = fuel;
	}

	public String getEcoType() {
		return ecoType;
	}

	public void setEcoType(String ecoType) {
		this.ecoType = ecoType;
	}

	
	@Override
	public String toString() {
		return super.toString() + "\nFuel: " + fuel + ", EcoType: " + ecoType;
	}

}
