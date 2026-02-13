package model;

public class Employee implements Payable{
	
	private String firstName;
	private String lastName;
	private String socialSecurityNumber;
    private Address adresa;

	@Override
	public double getPaymentAmount() {
		return 0;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getSocialSecurityNumber() {
		return socialSecurityNumber;
	}

	public void setSocialSecurityNumber(String socialSecurityNumber) {
		this.socialSecurityNumber = socialSecurityNumber;
	}

	public Address getAdresa() {
		return adresa;
	}

	public void setAdresa(Address adresa) {
		this.adresa = adresa;
	}

	public Employee(String firstName, String lastName, String socialSecurityNumber, Address adresa) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.socialSecurityNumber = socialSecurityNumber;
		this.adresa = adresa;
	}

	public Employee() {
	
	}

	@Override
	public String toString() {
		
		return super.toString() +", firstName " + firstName +
				", lastName " + lastName + ", socialSecurityNumber " + socialSecurityNumber +
				", adresa " + adresa;
	}
	
	
	
	
	
	
	
	

}
