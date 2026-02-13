package model;


public class ApplicationTest {

	public static void main(String[] args) {
		Address adresa1 = new Address("Stanoja Stanojevica", "4", "Srbija");
		System.out.println(adresa1.toString());
		
		HourlyEmployee radnik1 = new HourlyEmployee ("Pera", "Peric", "abcd123",
				new Address("Rumenacki put", "45", "Srbija"), 1000.00, 30.00);
		
		
		
		System.out.println(radnik1.toString());
		System.out.println(radnik1.getAdresa());
		System.out.println(radnik1.getPaymentAmount());

		HourlyEmployee radnik2 = new HourlyEmployee(); 
		radnik2.setFirstName("Nikola");
		radnik2.setLastName("Nikolic");
		System.out.println(radnik2.toString());
		

	}

}
