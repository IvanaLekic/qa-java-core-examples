package demo.model;

public class ShopOwner extends Person {

	private String companyNumber;

	public ShopOwner(String name, String surname, String companyNumber) {
		super(name, surname);
		this.companyNumber = companyNumber;
	}

	public String getCompanyNumber() {
		return companyNumber;
	}

	public void setCompanyNumber(String companyNumber) {
		this.companyNumber = companyNumber;
	}

	@Override
	public String toString() {
		return super.toString() + ", company number: " + companyNumber;
	}

}
