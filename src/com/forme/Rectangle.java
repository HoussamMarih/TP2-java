package com.forme;

public class Rectangle extends Forme {
	private double longueur;
	private double largeur;
	
	public Rectangle(double longueur, double largeur) {
		this.longueur = longueur;
		this.largeur = largeur;
	}
	
	public double calculerAir() {
		return longueur*largeur;
	}
	public void afficherType() {
		System.out.println("Rectangle");
	}

	public double getLongueur() {
		return longueur;
	}

	public double getLargeur() {
		return largeur;
	}

}
