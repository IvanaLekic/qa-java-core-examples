package model;

public class Address {
	
	private String street;
	private String number;
	private String country;
	
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	public Address(String street, String number, String country) {
		super();
		this.street = street;
		this.number = number;
		this.country = country;
	}
	
	public Address() {
	}
	
	@Override
	public String toString() {
		return "street " + street + ", number " + number + ", country " + country ;
	}
	
	
	
	

}
