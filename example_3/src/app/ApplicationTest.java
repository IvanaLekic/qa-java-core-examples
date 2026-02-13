package app;

import model.Address;
import model.HourlyEmployee;
import model.Invoice;
import model.SalariedEmployee;

public class ApplicationTest {

	public static void main(String[] args) {

		// instancitamo objekt klase Address pozivanjem njegovog konstruktora sa
		// parametrima
		Address address1 = new Address("Novosadkog Sajma", "5", "Srbija");

		// drugi nacin za instanciranje jeste da se pozove prazan konstruktor, a da se
		// zatim polja setuju pozivanjem settera za svako polje
		Address address2 = new Address();
		address2.setStreet("Puskinova");
		address2.setNumber("53");
		address2.setCountry("Srbija");

		// instancitamo objekt klase HourlyEmployee pozivanjem njegovog konstruktora sa
		// parametrima. Ukoliko ne zelite da prosledite neki parametar koji je objektog
		// tipa, kao sto je slucaj sa adresom unutar drugog zaposlenog, mozete
		// jednostavno proslediti null
		HourlyEmployee employee1 = new HourlyEmployee("Milan", "Milanic", "133323", address1, 151.6, 33);
		HourlyEmployee employee2 = new HourlyEmployee("Sima", "Simic", "12443", null, 151.6, 47);

		// pozivamo explicitno toString metodu employee1
		System.out.println(employee1);
		// a zatim i ispisujemo string koji dobijamo konkateniranjem sledecih stringova
		// izmedju ostalog pozivamo i metodu getPaymentAmount da bismo dobili zaradu
		// S ozbirom da je broj radnik sati ovog zaposlenog 33, ocekujemo da ce
		// izvrsavanje uci u ELSE deo
		System.out.println("Plata radnika " + employee1.getFirstName() + " iznosi: " + employee1.getPaymentAmount());

		// isto radimo i za drugog zaposlenog. S ozbirom da je broj radnik sati ovog
		// zaposlenog 47, ocekujemo da ce izvrsavanje uci u IF deo metode
		System.out.println(employee2);
		System.out.println("Plata radnika " + employee2.getFirstName() + " iznosi: " + employee2.getPaymentAmount());

		// instancitamo objekt klase Invoice pozivanjem njegovog konstruktora sa
		// parametrima
		Invoice invoice1 = new Invoice("Plazma", "Keks", 10, 100);
		Invoice invoice2 = new Invoice("Mleko", "", 20, 99);
		System.out.println(invoice1);
		System.out.println("Cena proizvoda " + invoice1.getItemName() + " iznosi: " + invoice1.getPaymentAmount());
		System.out.println(invoice2);
		System.out.println("Cena proizvoda " + invoice2.getItemName() + " iznosi: " + invoice2.getPaymentAmount());

		// instancitamo objekt klase SalariedEmployee pozivanjem njegovog konstruktora
		// sa
		// parametrima
		SalariedEmployee salariedEmployee1 = new SalariedEmployee("Dusan", "Dusanovic", "321", address2, 7003.3);
		SalariedEmployee salariedEmployee2 = new SalariedEmployee("Petar", "Petrovic", "34421", null, 4467.6);
		System.out.println(salariedEmployee1);
		System.out.println("Plata radnika " + salariedEmployee1.getFirstName() + " iznosi: "
				+ salariedEmployee1.getPaymentAmount());
		System.out.println(salariedEmployee2);
		System.out.println("Plata radnika " + salariedEmployee2.getFirstName() + " iznosi: "
				+ salariedEmployee2.getPaymentAmount());

	}

}
