package model;

import java.util.ArrayList;

public class Nastavnik extends Covek {

	private double koeficijent;
	private int godineStaza;
	private int brojObjavljenihRadova;
	private ArrayList<Predmet> listaPredmeta;

	public Nastavnik() {
		super();
	}

	public Nastavnik(String ime, String prezime, double koeficijent, int godineStaza, int brojObjavljenihRadova,
			ArrayList<Predmet> listaPredmeta) {
		super(ime, prezime);
		this.koeficijent = koeficijent;
		this.godineStaza = godineStaza;
		this.brojObjavljenihRadova = brojObjavljenihRadova;
		this.listaPredmeta = listaPredmeta;
	}

	// konstruktor sa paremetrima
	// konstruktor ne prima listu predmeta, ali se u telu istog prilikom instanciranja Nastavnika
	// postvlja da ima praznu listu predmeta
	public Nastavnik(String ime, String prezime, double koeficijent, int godineStaza, int brojObjavljenihRadova) {
		super(ime, prezime);
		this.koeficijent = koeficijent;
		this.godineStaza = godineStaza;
		this.brojObjavljenihRadova = brojObjavljenihRadova;
		this.listaPredmeta = new ArrayList<Predmet>();
	}

	public double getKoeficijent() {
		return koeficijent;
	}

	public void setKoeficijent(double koeficijent) {
		this.koeficijent = koeficijent;
	}

	public int getGodineStaza() {
		return godineStaza;
	}

	public void setGodineStaza(int godineStaza) {
		this.godineStaza = godineStaza;
	}

	public int getBrojObjavljenihRadova() {
		return brojObjavljenihRadova;
	}

	public void setBrojObjavljenihRadova(int brojObjavljenihRadova) {
		this.brojObjavljenihRadova = brojObjavljenihRadova;
	}

	public ArrayList<Predmet> getListaPredmeta() {
		return listaPredmeta;
	}

	public void setListaPredmeta(ArrayList<Predmet> listaPredmeta) {
		this.listaPredmeta = listaPredmeta;
	}

	@Override
	public String toString() {
		return "Nastavnik [koeficijent=" + koeficijent + ", godineStaza=" + godineStaza + ", brojObjavljenihRadova="
				+ brojObjavljenihRadova + ", listaPredmeta=" + listaPredmeta + "]";
	}

	public double getPlata(double umnozak) {

		double plata = this.koeficijent * this.godineStaza + 12.9 * umnozak;
		return plata;

	}

	public ArrayList<String> getNaziviPredmeta() {

		// inicijalizujem listu Stringova koja ce mi biti povratna vrednost na praznu
		// listu
		ArrayList<String> naziviPredmeta = new ArrayList<String>();

		// iteriramo kroz sve predmete profesora

		for (Predmet predmet : this.listaPredmeta) {
			// naziv predmeta dodajemo u listru stringova naziva
			naziviPredmeta.add(predmet.getNaziv());
		}

		// klasična for petlja, kod ispod je zamena za for each petlju
		// obe rade istu stvar
//		for(int i=0; i<this.listaPredmeta.size(); i++) {
//			Predmet tekuciPredmet = this.listaPredmeta.get(i);
//			listaNazivaPredmeta.add(tekuciPredmet.getNaziv());
//		}

		return naziviPredmeta;
	}

}
