package app;

import java.util.ArrayList;

import model.Asistent;
import model.Fakultet;
import model.Nastavnik;
import model.Predmet;
import model.Profesor;
import model.Student;

public class Test {

	public static void main(String[] args) {

		// kreiramo uslove za proveru metoda iz klase Fakultet
		// treba nam jedan fakultet i lista asistenata koji su na tom fakultetu
		Asistent asistent1 = new Asistent("Marko", "Markovic", 1.5, 3, 10, "prva", "kompajleri");
		Asistent asistent2 = new Asistent("Ana", "Anic", 2.3, 5, 14, "treca", "vestacka inteligencija");
		Asistent asistent3 = new Asistent("Jelena", "Jelenic", 1.2, 1, 1, "prva", "optimizacija");

		// kreiramo praznu listu ciji su tipovi Nastavnik
		// zbog nasleđivanja bez problema objekte tipa Asistent
		// dodajemo u listu koja očekuje objekte klase Nastavnik
		ArrayList<Nastavnik> listaAsistenataNaFakultetu = new ArrayList<Nastavnik>();
		listaAsistenataNaFakultetu.add(asistent1);
		listaAsistenataNaFakultetu.add(asistent2);
		listaAsistenataNaFakultetu.add(asistent3);

		// kreiramo objekat tipa Fakultet pozivajući njegov konstrktor sa parametrima
		// fakultetu prosleđujemo i malopre kreiranu listu nastavnika koji rade na
		// fakultetu
		Fakultet fakultet = new Fakultet("FTN", "Trg Dositeja Obradovica 6", "Novi Sad", 14000,
				listaAsistenataNaFakultetu);
		System.out.println("Naziv fakulteta: " + fakultet.getNaslov());
		System.out.println("Lista dodatnih interesovanja asistenata: " + fakultet.getSpisakDodatnihInteresovanja());

		// kreiramo uslove za proveru metode iz klase Student
		// treba nam lista predmeta koje stuent slusa, a i sam student
		Predmet predmet1 = new Predmet("OOP1");
		Predmet predmet2 = new Predmet("Matematicka Analiza");
		Predmet predmet3 = new Predmet("Baze");

		// u slucaju da nismo napravili konstruktor sa jednim paremtrom Naziv
		// mogli smo da predmete kreiramo na i sledeći način

		/*
		 * Predmet predmet1 = new Predmet(); predmet1.setNaziv("OOP1");
		 * 
		 * Predmet predmet2 = new Predmet(); predmet2.setNaziv("Matematicka Analiza");
		 * 
		 * Predmet predmet3 = new Predmet(); predmet3.setNaziv("Baze");
		 */

		ArrayList<Predmet> listaPredmetaKojeStudentSlusa = new ArrayList<Predmet>();
		listaPredmetaKojeStudentSlusa.add(predmet1);
		listaPredmetaKojeStudentSlusa.add(predmet2);
		listaPredmetaKojeStudentSlusa.add(predmet3);

		Student student1 = new Student("Pera", "Peric", "racunarstvo", "cetvrta godina", true,
				listaPredmetaKojeStudentSlusa);

		System.out.println("Lista svih predmeta koje student " + student1.getIme() + " " + student1.getPrezime() + " slusa : " + student1.getSvaImenaPredmetaKojeSlusa());

		// kreiramo uslove za proveru metode iz klase Nastavnik
		// treba nam lista predmeta koje nastavnik predaje, a i sam nastavnik
		// iskoristicemo prethodno kreirane predmete, da ne kreiramo opet, a trebaju nam
		// samo nazivi
		ArrayList<Predmet> listaPredmetaKojeNastavnikPredaje = new ArrayList<Predmet>();
		listaPredmetaKojeNastavnikPredaje.add(predmet1);
		listaPredmetaKojeNastavnikPredaje.add(predmet2);
		listaPredmetaKojeNastavnikPredaje.add(predmet3);

		Nastavnik nastavnik1 = new Nastavnik("Aleksa", "Aleksic", 4.5, 20, 35, listaPredmetaKojeNastavnikPredaje);

		System.out.println("Iznos plate nastavnika " + nastavnik1.getIme() + " " + nastavnik1.getPrezime() + " : " + nastavnik1.getPlata(1.6));
		System.out.println("Lista predmeta koje nastavnik " + nastavnik1.getIme()+ " " + nastavnik1.getPrezime() +" predaje: " + nastavnik1.getNaziviPredmeta());

		// kreiramo uslove za proveru metode iz klase Profesor
		// treba nam lista asistenata koji rade za profesora, a i sam profesor
		// iskoristicemo prethodno kreirane asistente u zadatku 1, da ne kreiramo opet
		ArrayList<Asistent> listaAsistenataKodProfesora = new ArrayList<Asistent>();
		listaAsistenataKodProfesora.add(asistent1);
		listaAsistenataKodProfesora.add(asistent2);
		listaAsistenataKodProfesora.add(asistent3);
		
		Profesor profesor1 = new Profesor("Janko", "Jankovic", 4.6, 25, 67, listaAsistenataKodProfesora);
		System.out.println("Lista asisnata kod profesora " + profesor1.getIme()+" " + profesor1.getPrezime()+" : " + profesor1.getImenaAsistenata());
		System.out.println("Suma plata asistenata kod profesora " + profesor1.getIme()+" " + profesor1.getPrezime()+" : " + profesor1.getSumaPlataAsistenata());

	}

}
