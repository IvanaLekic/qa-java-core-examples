package model;

import java.util.ArrayList;

public class Fakultet {

	private String ime;
	private String adresa;
	private String grad;
	private int brojStudenata;
	private ArrayList<Nastavnik> nastavnici;

	public Fakultet() {
		super();
	}

	public Fakultet(String ime, String adresa, String grad, int brojStudenata, ArrayList<Nastavnik> nastavnici) {
		super();
		this.ime = ime;
		this.adresa = adresa;
		this.grad = grad;
		this.brojStudenata = brojStudenata;
		this.nastavnici = nastavnici;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getAdresa() {
		return adresa;
	}

	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		this.grad = grad;
	}

	public int getBrojStudenata() {
		return brojStudenata;
	}

	public void setBrojStudenata(int brojStudenata) {
		this.brojStudenata = brojStudenata;
	}

	public ArrayList<Nastavnik> getNastavnici() {
		return nastavnici;
	}

	public void setNastavnici(ArrayList<Nastavnik> nastavnici) {
		this.nastavnici = nastavnici;
	}

	@Override
	public String toString() {
		return "Fakultet [ime=" + ime + ", adresa=" + adresa + ", grad=" + grad + ", brojStudenata=" + brojStudenata
				+ ", nastavnici=" + nastavnici + "]";
	}

	public String getNaslov() {
		// konkatenacija stringova
		return this.ime + " " + this.grad + "[" + this.brojStudenata + "]";
	}

	public ArrayList<String> getSpisakDodatnihInteresovanja() {
		// napravimo praznu listu u koju cemo stavljati nazive interesovanja
		// svaki element liste je tipa String
		ArrayList<String> listaInteresovanja = new ArrayList<String>();

		// idemo redom kroz listu nastavnika
		for (Nastavnik nastavnik : this.nastavnici) {

			// proverimo da li je nastavnik u stvari asistent (posto moze biti i profesor,
			// koji nema dodatna interesovanja)
			if (nastavnik instanceof Asistent) {

				// Kastujemo (typecast) nastavnika i predstavimo ga kao objekat tipa Asistent,
				// da bi mogli pozvati geter za dodatna interesovanja
				Asistent tekuciAsistent = (Asistent) nastavnik;
				listaInteresovanja.add(tekuciAsistent.getDodatnoInteresovanje());
			}
		}

		// drugi nacin
		// for (int i = 0; i < nastavnici.size(); i++) {
		// 	Nastavnik nastavnik = nastavnici.get(i);
			
		// 	if (nastavnik instanceof Asistent) {
		// 		Asistent tekuciAsistent = (Asistent) nastavnik;
		// 		listaInteresovanja.add(tekuciAsistent.getDodatnoInteresovanje());
		// 	}
		// }
		return listaInteresovanja;
	}

}
