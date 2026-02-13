package demo.model;

import java.util.ArrayList;
import java.util.List;

public class Shop {

	private String name;
	private ShopOwner owner;
	private List<Product> shopOffer;

	/*
	 * Shop constructor, shop offer if empty at the begining
	 */

	public Shop(String name, ShopOwner owner) {
		super();
		this.name = name;
		this.owner = owner;
		this.shopOffer = new ArrayList<Product>();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ShopOwner getOwner() {
		return owner;
	}

	public void setOwner(ShopOwner owner) {
		this.owner = owner;
	}

	public List<Product> getShopOffer() {
		return shopOffer;
	}

	/*
	 * Method is adding one Product to our offer
	 */
	public void addToShopOffer(Product p) {
		this.shopOffer.add(p);
	}

	/*
	 * Method is returning string with names and barcodes of all products in shop
	 */
	public String printShopOffer() {
		String retVal = "";
		for (Product p : this.shopOffer) {
			retVal += "\n" + p.getName() + " [" + p.getBarcode() + "]";
		}
		return retVal;
	}

	@Override
	public String toString() {
		String retVal = "*************** \nShop: " + name + ", owner: " + owner;
		if (this.shopOffer.size() > 0) {
			retVal += "\nShop Offer:" + printShopOffer();
		}
		return retVal;
	}

}
