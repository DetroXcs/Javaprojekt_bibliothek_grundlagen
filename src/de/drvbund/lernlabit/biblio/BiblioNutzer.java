package de.drvbund.lernlabit.biblio;

public class BiblioNutzer {
	
	private String vorname;
	private String nachname;
	private int ausleiher_id;
	private String email;
	
	public BiblioNutzer() {
	}
	
	public BiblioNutzer(String v, String n, int a, String m) {
		this.vorname = v;
		this.nachname = n;
		this.ausleiher_id = a;
		this.email = m;
	}
	
	public String getVorname() {
		return vorname;
	}
	public void setVorname(String vorname) {
		this.vorname = vorname;
	}
	public String getNachname() {
		return nachname;
	}
	public void setNachname(String nachname) {
		this.nachname = nachname;
	}
	public int getAusleiher_id() {
		return ausleiher_id;
	}
	public void setAusleiher_id(int ausleiher_id) {
		this.ausleiher_id = ausleiher_id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
	    return vorname + " " + nachname + " (ID: " + ausleiher_id + ") " + "Email: [" + email + "]";
	}
	
	
	
}
