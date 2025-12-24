package com.forme;

public class Cercle extends Forme {
	private static final double  PI=3.14;
	private double rayon;

	public Cercle(double rayon) {
		this.rayon = rayon;
	}
	public double calculerAir() {
		return PI*Math.pow(rayon,2);
	}
	public void afficherType() {
		System.out.println("Cercle");
	}
	public double getRayon() {
		return this.rayon;
	}
}
