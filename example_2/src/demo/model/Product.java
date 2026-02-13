package demo.model;

import java.util.Date;

import demo.interfaces.Salable;

public class Product implements Salable {

	private String name;
	private String barcode;
	private Date date;

	public Product() {
		name = "N/A";
		barcode = "";
	}

	public Product(String name, String barcode, Date date) {
		super();
		this.name = name;
		this.barcode = barcode;
		this.date = date;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBarcode() {
		return barcode;
	}

	public void setBarcode(String barcode) {
		this.barcode = barcode;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	
	@Override
	public String toString() {
		String retVal = "=============";
		retVal += "\n" + name + " (" + barcode + ")\nDate: " + date;
		retVal += "\nIs it ok to sell it: " + isSalable();
		return retVal;
	}

	/*
	 * We need to override this method because of Salable interface
	 * isSalable always returning true
	 */
	@Override
	public boolean isSalable() {
		return true;
	}

}
