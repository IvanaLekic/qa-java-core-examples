package model;

public class Invoice implements Payable {
	private String itemName;
	private String itemDescription;
	private int quantity;
	private double pricePerItem;
	
	@Override
	public double getPaymentAmount() {
	  return pricePerItem * quantity;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getItemDescription() {
		return itemDescription;
	}

	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPricePerItem() {
		return pricePerItem;
	}

	public void setPricePerItem(double pricePerItem) {
		this.pricePerItem = pricePerItem;
	}

	public Invoice(String itemName, String itemDescription, int quantity, double pricePerItem) {
		super();
		this.itemName = itemName;
		this.itemDescription = itemDescription;
		this.quantity = quantity;
		this.pricePerItem = pricePerItem;
	}

	public Invoice() {
	
	}
	

	@Override
	public String toString() {
		
		return super.toString() + ", itemName " + itemName + ", itemDescription " + itemDescription +
				", quantity " + quantity + ", pricePerItem " + pricePerItem;
	}
	
	
	
	

}
