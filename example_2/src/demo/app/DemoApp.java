package demo.app;

import java.util.Date;

import demo.model.Car;
import demo.model.FoodProduct;
import demo.model.Product;
import demo.model.Shop;
import demo.model.ShopOwner;

public class DemoApp {

	public static void main(String[] args) {
		Date now = new Date();
		Date expirationDate = new Date();
		expirationDate.setTime(expirationDate.getTime() + 10000);

		// Creating few Products
		Product a = new Product("Box", "860234235235", now);

		// This is calling a.toString()
		System.out.println(a);

		Product b = new FoodProduct("Apple", "8609123445081", now, expirationDate);

		// ovde ce se pozvati prava verzija toString iz nasledjenog objekta
		// iako je b referenca na Proizvod
		printProduct(b);

		FoodProduct c = new FoodProduct("Meat", "385641331254", now, expirationDate);
		Car d = new Car("VW", "34524523", now, "dizel", "euro4");

		printProduct(c);
		printProduct(d);

		// Shop creation
		ShopOwner owner = new ShopOwner("John", "Smith", "1234567");
		Shop shop = new Shop("MyShop1", owner);
		printAll(shop);

		/*
		 * now we are adding Products to Shop
		 */
		shop.addToShopOffer(a);
		shop.addToShopOffer(c);
		shop.addToShopOffer(d);

		printAll(shop);
	}

	// polimorfizam po tipu parametra funkcije
	public static void printProduct(Product p) {
		System.out.println(p);
	}

	public static void printAll(Object o) {
		System.out.println(o);
	}

}
