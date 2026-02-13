package model;

public class HourlyEmployee extends Employee {
	private double salaryPerHour;
	private double hours;
	
	@Override
	public double getPaymentAmount() {
		if(hours <= 40){
			return hours * salaryPerHour;
			
		}else{
			return ((hours-40)* 1.5 * salaryPerHour) + (salaryPerHour * 40);
		}
		
	}

	public double getSalaryPerHour() {
		return salaryPerHour;
	}

	public void setSalaryPerHour(double salaryPerHour) {
		this.salaryPerHour = salaryPerHour;
	}

	public double getHours() {
		return hours;
	}

	public void setHours(double hours) {
		this.hours = hours;
	}

	public HourlyEmployee(String firstName, String lastName, String socialSecurityNumber, Address adresa,
			double salaryPerHour, double hours) {
		super(firstName, lastName, socialSecurityNumber, adresa);
		this.salaryPerHour = salaryPerHour;
		this.hours = hours;
	}

	public HourlyEmployee() {
	
	}

	@Override
	public String toString() {

		return super.toString() + ", salaryPerHour " + salaryPerHour + ", hours " + hours;
	}
	
	
	
	
	

}
