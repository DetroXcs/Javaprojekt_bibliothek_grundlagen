package de.drvbund.lernlabit.biblio;

public class Buecher {
	
	private int id;
	private String titel;
	private String autor;
	private int jahr;
	private double preis;
	private int ausgeliehen = 0;
	private int ausleiher_id;
	
	public Buecher(String btitel, String bautor, int bjahr, double bpreis) {
		
		this.titel = btitel;
		this.autor = bautor;
		this.jahr = bjahr;
		this.preis = bpreis;
		
	}
	
	public Buecher() {
		
	}
	
	public void setId(int id) {
		this.id = id;
	}
	public String getTitel() {
		return titel;
	}
	public void setTitel(String titel) {
		this.titel = titel;
	}
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public int getJahr() {
		return jahr;
	}
	public void setJahr(int jahr) {
		this.jahr = jahr;
	}
	public double getPreis() {
		return preis;
	}
	public void setPreis(double preis) {
		this.preis = preis;
	}
	public int getAusgeliehen() {
		return ausgeliehen;
	}
	public void setAusgeliehen(int ausgeliehen) {
		this.ausgeliehen = ausgeliehen;
	}
	public int getAusleiher_id() {
		return ausleiher_id;
	}
	public void setAusleiher_id(int ausleiher_id) {
		this.ausleiher_id = ausleiher_id;
	}
	public int getId() {
		return id;
	}
	@Override
	public String toString() {
	    return "Buch: " + titel + " "+ "Autor: " + autor + ", Preis: " + preis + "€" + " Ist ausgeliehen " + ausgeliehen + " Ausleiher NR: " + ausleiher_id;
	}
	
}
