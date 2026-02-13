package model;

import java.util.ArrayList;

public class Student extends Covek {

	private String smer;
	private String godinaStudija;
	private boolean budzet;
	private ArrayList<Predmet> predmeti;

	public Student() {
		super();
	}

	public Student(String ime, String prezime, String smer, String godinaStudija, boolean budzet,
			ArrayList<Predmet> predmeti) {
		super(ime, prezime);
		this.smer = smer;
		this.godinaStudija = godinaStudija;
		this.budzet = budzet;
		this.predmeti = predmeti;
	}

	public String getSmer() {
		return smer;
	}

	public void setSmer(String smer) {
		this.smer = smer;
	}

	public String getGodinaStudija() {
		return godinaStudija;
	}

	public void setGodinaStudija(String godinaStudija) {
		this.godinaStudija = godinaStudija;
	}

	public boolean isBudzet() {
		return budzet;
	}

	public void setBudzet(boolean budzet) {
		this.budzet = budzet;
	}

	public ArrayList<Predmet> getPredmeti() {
		return predmeti;
	}

	public void setPredmeti(ArrayList<Predmet> predmeti) {
		this.predmeti = predmeti;
	}

	@Override
	public String toString() {
		return "Student [smer=" + smer + ", godinaStudija=" + godinaStudija + ", budzet=" + budzet + ", predmeti="
				+ predmeti + "]";
	}

	public ArrayList<String> getSvaImenaPredmetaKojeSlusa() {
		// napravimo praznu listu u koju cemo stavljati imena predmeta
		ArrayList<String> listaImenaPredmeta = new ArrayList<String>();

		// prolazimo kroz listu svih predemta koje student slusa, i izvlacimo samo
		// nazive predmeta
		for (Predmet predmet : this.predmeti) {
			listaImenaPredmeta.add(predmet.getNaziv());
		}

//		for (int i = 0; i < this.predmeti.size(); i++) {
//			Predmet tekuciPredmet = this.predmeti.get(i);
//			listaImenaPredmeta.add(tekuciPredmet.getNaziv());
//		}
		return listaImenaPredmeta;
	}

}
