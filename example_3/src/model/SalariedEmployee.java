package model;

public class SalariedEmployee extends Employee {
	private double weeklySalary;

	@Override
	public double getPaymentAmount() {
	
		return weeklySalary;
	}

	public double getWeeklySalary() {
		return weeklySalary;
	}

	public void setWeeklySalary(double weeklySalary) {
		this.weeklySalary = weeklySalary;
	}

	public SalariedEmployee(String firstName, String lastName, String socialSecurityNumber, Address adresa,
			double weeklySalary) {
		super(firstName, lastName, socialSecurityNumber, adresa);
		this.weeklySalary = weeklySalary;
	}

	public SalariedEmployee() {
	
	}

	@Override
	public String toString() {
		return super.toString() + ", weeklySalary " + weeklySalary;
	}
	
	
	
	
	
	

}
