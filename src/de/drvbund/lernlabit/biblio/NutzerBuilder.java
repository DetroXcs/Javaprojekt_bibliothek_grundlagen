package de.drvbund.lernlabit.biblio;

public class NutzerBuilder {
	
	private String vorname;
	private String nachname;
	private int ausleiher_id;
	private String email;
	
	public NutzerBuilder(String v, String n) {
		this.vorname = v;
		this.nachname = n;	
	}
	
	public NutzerBuilder withMail(String m) {
		this.email = m;
		return this;
	}
}
