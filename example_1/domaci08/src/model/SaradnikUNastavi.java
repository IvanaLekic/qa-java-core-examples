package model;

import java.util.ArrayList;

public class SaradnikUNastavi extends Asistent {

	private double trenutniProsekNaOsnovnimStudijama;

	public SaradnikUNastavi() {
		super();
	}

	public SaradnikUNastavi(String ime, String prezime, double koeficijent, int godineStaza, int brojObjavljenihRadova,
			ArrayList<Predmet> listaPredmeta, String godinaStudija, String dodatnoInteresovanje,
			double trenutniProsekNaOsnovnimStudijama) {
		super(ime, prezime, koeficijent, godineStaza, brojObjavljenihRadova, listaPredmeta, godinaStudija,
				dodatnoInteresovanje);
		this.trenutniProsekNaOsnovnimStudijama = trenutniProsekNaOsnovnimStudijama;
	}

	public double getTrenutniProsekNaOsnovnimStudijama() {
		return trenutniProsekNaOsnovnimStudijama;
	}

	public void setTrenutniProsekNaOsnovnimStudijama(double trenutniProsekNaOsnovnimStudijama) {
		this.trenutniProsekNaOsnovnimStudijama = trenutniProsekNaOsnovnimStudijama;
	}

	@Override
	public String toString() {
		return "SaradnikUNastavi [trenutniProsekNaOsnovnimStudijama=" + trenutniProsekNaOsnovnimStudijama + "]";
	}

}
