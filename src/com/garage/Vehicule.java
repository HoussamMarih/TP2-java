package com.garage;

public class Vehicule {
	private String marque;
	private String modele;
	private int annee;
	
	public Vehicule(String ma,String mo,int an) {
		this.marque=ma;
		this.modele=mo;
		this.annee=an;
	}
	public void afficherDetails() {
		System.out.println("Marque: ["+marque +"] , "+"Modele: "+"["+modele+"] , "+"Annee: ["+annee+"]");
	}
	
}
