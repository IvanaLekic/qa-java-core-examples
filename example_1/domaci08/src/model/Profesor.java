package model;

import java.util.ArrayList;

public class Profesor extends Nastavnik {

	private ArrayList<Asistent> listaAsistenata;

	public Profesor() {
		super();
	}

	public Profesor(String ime, String prezime, double koeficijent, int godineStaza, int brojObjavljenihRadova,
			ArrayList<Predmet> listaPredmeta, ArrayList<Asistent> listaAsistenata) {
		super(ime, prezime, koeficijent, godineStaza, brojObjavljenihRadova, listaPredmeta);
		this.listaAsistenata = listaAsistenata;
	}

	// kreiramo dodatni konstruktor
	public Profesor(String ime, String prezime, Double koeficijent, Integer godineStaza, Integer brojObjavljenihRadova,
			ArrayList<Asistent> listaAsistenata) {
		super(ime, prezime, koeficijent, godineStaza, brojObjavljenihRadova);
		this.listaAsistenata = listaAsistenata;
	}

	public ArrayList<Asistent> getListaAsistenata() {
		return listaAsistenata;
	}

	public void setListaAsistenata(ArrayList<Asistent> listaAsistenata) {
		this.listaAsistenata = listaAsistenata;
	}

	@Override
	public String toString() {
		return "Profesor [listaAsistenata=" + listaAsistenata + "]";
	}

	public ArrayList<String> getImenaAsistenata() {
		// napravimo praznu listu u koju cemo stavljati imena asistenata
		ArrayList<String> listaImenaAsistenata = new ArrayList<String>();

		for (Asistent asistent : this.getListaAsistenata()) {
			// pristupamo geterima za ime i prezime
			// iako se ne nalaze direktno unutar klase asistent
			// to su metode "dede" tj. klase Covek
			String imeIPrezimeAsistenta = asistent.getIme() + " " + asistent.getPrezime();
			listaImenaAsistenata.add(imeIPrezimeAsistenta);
		}

		// prolazimo kroz listu svih asistenata, i izvlacimo samo imena
		// ponovo kod ispod je ekvivalentan petlji iznad
//		for (int i = 0; i < this.listaAsistenata.size(); i++) {
//			Asistent tekuciAsistent = (Asistent) this.listaAsistenata.get(i);
//			String imeAsistenta = tekuciAsistent.getIme() + " " + tekuciAsistent.getPrezime();
//			listaImenaAsistenata.add(imeAsistenta);
//		}
		return listaImenaAsistenata;
	}

	public double getSumaPlataAsistenata() {
		// postavimo pocetnu sumu plata na nulu
		Double sumaPlata = 0.0;
		Double umnozak = 1.0;

		for (Asistent asistent : this.getListaAsistenata()) {
			double plataTekucegAsistenta = asistent.getPlata(umnozak);

			sumaPlata += plataTekucegAsistenta;
		}

		// ponovo kod ispod je ekvivalentan petlji iznad
//		for (int i = 0; i < this.listaAsistenata.size(); i++) {
//			double plataTekucegAsistenta = this.listaAsistenata.get(i).getPlata(umnozak);
//			// na vec postojecu sumu plata dodajemo platu tekuceg asistenta
//			sumaPlata += plataTekucegAsistenta;
//		}
		return sumaPlata;
	}

}
