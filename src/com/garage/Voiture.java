package com.garage;

public class Voiture extends Vehicule {
private int nombreDePortes;

public Voiture(String ma, String mo, int an,int nbr) {
	super(ma, mo, an);
	this.nombreDePortes=nbr;
}

public void afficherDetails() {	
	System.out.println("info voiture");
	super.afficherDetails();
	System.out.println("NombreDePortes : ["+nombreDePortes+"]");
}
}
