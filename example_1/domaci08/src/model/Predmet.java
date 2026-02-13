package model;

import java.util.ArrayList;

public class Predmet {

	private String naziv;
	private Profesor profesor;
	private ArrayList<Asistent> asistenti;
	private ArrayList<Student> studenti;

	public Predmet() {
		super();
	}

	// ovaj konstrktor nam je zgodan kako bismo napravili predmete koji imaju samo naziv
	public Predmet(String naziv) {
		super();
		this.naziv = naziv;
		this.profesor = null;
		this.asistenti = new ArrayList<Asistent>();
		this.studenti = new ArrayList<Student>();
	}

	public Predmet(String naziv, Profesor profesor, ArrayList<Asistent> asistenti, ArrayList<Student> studenti) {
		super();
		this.naziv = naziv;
		this.profesor = profesor;
		this.asistenti = asistenti;
		this.studenti = studenti;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public Profesor getProfesor() {
		return profesor;
	}

	public void setProfesor(Profesor profesor) {
		this.profesor = profesor;
	}

	public ArrayList<Asistent> getAsistenti() {
		return asistenti;
	}

	public void setAsistenti(ArrayList<Asistent> asistenti) {
		this.asistenti = asistenti;
	}

	public ArrayList<Student> getStudenti() {
		return studenti;
	}

	public void setStudenti(ArrayList<Student> studenti) {
		this.studenti = studenti;
	}

	@Override
	public String toString() {
		return "Predmet [naziv=" + naziv + ", profesor=" + profesor + ", asistenti=" + asistenti + ", studenti="
				+ studenti + "]";
	}

}
