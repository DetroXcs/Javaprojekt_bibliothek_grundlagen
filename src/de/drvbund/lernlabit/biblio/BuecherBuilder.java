package de.drvbund.lernlabit.biblio;

public class BuecherBuilder {
	
	private String titel;
	private String autor;
	private int jahr;
	private double preis;
	
	public BuecherBuilder(String btitel, String bautor ) {
		this.titel = btitel;
		this.autor = bautor;
	}
	
	public BuecherBuilder withPreis(double bpreis) {
		this.preis = bpreis;
		return this;
	}
	
	public BuecherBuilder withJahr(int bjahr) {
		this.jahr =  bjahr;
		return this;
	}
	
	public Buecher build() {
		return new Buecher(titel, autor, jahr, preis);
	}
	
}
