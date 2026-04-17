package de.drvbund.lernlabit.biblio;

public class BiblioMitarbeiter {
	
	private int id;
	private String voranme;
	private String nachname;
	private String passwort;
	private String benutzername;
	
	public BiblioMitarbeiter() {
		
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getVoranme() {
		return voranme;
	}
	public void setVoranme(String voranme) {
		this.voranme = voranme;
	}
	public String getNachname() {
		return nachname;
	}
	public void setNachname(String nachname) {
		this.nachname = nachname;
	}
	public String getPasswort() {
		return passwort;
	}
	public void setPasswort(String passwort) {
		this.passwort = passwort;
	}
	public String getBenutzername() {
		return benutzername;
	}
	public void setBenutzername(String benutzername) {
		this.benutzername = benutzername;
	}
	
	
	
}
