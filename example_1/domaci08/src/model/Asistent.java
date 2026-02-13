package model;

import java.util.ArrayList;

public class Asistent extends Nastavnik {

	private String godinaStudija;
	private String dodatnoInteresovanje;

	public Asistent() {
		super();
	}

	// ovaj konstrktor sluzi za testiranje metode iz klase Fakultet
	public Asistent(String ime, String prezime, Double koeficijent, Integer godineStaza, Integer brojObjavljenihRadova,
			String godinaStudija, String dodatnoInteresovanje) {
		super(ime, prezime, koeficijent, godineStaza, brojObjavljenihRadova);
		this.godinaStudija = godinaStudija;
		this.dodatnoInteresovanje = dodatnoInteresovanje;
	}

	public Asistent(String ime, String prezime, double koeficijent, int godineStaza, int brojObjavljenihRadova,
			ArrayList<Predmet> listaPredmeta, String godinaStudija, String dodatnoInteresovanje) {
		super(ime, prezime, koeficijent, godineStaza, brojObjavljenihRadova, listaPredmeta);
		this.godinaStudija = godinaStudija;
		this.dodatnoInteresovanje = dodatnoInteresovanje;
	}

	public String getGodinaStudija() {
		return godinaStudija;
	}

	public void setGodinaStudija(String godinaStudija) {
		this.godinaStudija = godinaStudija;
	}

	public String getDodatnoInteresovanje() {
		return dodatnoInteresovanje;
	}

	public void setDodatnoInteresovanje(String dodatnoInteresovanje) {
		this.dodatnoInteresovanje = dodatnoInteresovanje;
	}

	@Override
	public String toString() {
		return "Asistent [godinaStudija=" + godinaStudija + ", dodatnoInteresovanje=" + dodatnoInteresovanje + "]";
	}

}
