package demo.model;

import java.util.Date;

/*
 * This class inheretance Product and adds new attributes and methods
 */
public class FoodProduct extends Product {
	private Date expirationDate;

	public FoodProduct(String name, String barcode, Date date, Date expirationDate) {
		super(name, barcode, date);
		this.expirationDate = expirationDate;
	}

	public FoodProduct() {
		super();
	}

	public Date getExpirationDate() {
		return expirationDate;
	}

	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	@Override
	public String toString() {
		return super.toString() + "\nExpiration Date: " + expirationDate;
	}

	/*
	 * We are overriding method with special logic
	 * 
	 * @see demo.model.Product#isSalable()
	 */
	@Override
	public boolean isSalable() {
		Date now = new Date();

		// We can't sell product if expiration date is 1 hour before now
		// 1h = 360000ms
		return (expirationDate.getTime() >= now.getTime() + 3600000);
	}
}
