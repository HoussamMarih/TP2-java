package com.forme;

public class FormeTest {

	public static void main(String[] args) {
	Forme[] forme=new Forme[2];
	forme[0]=new Cercle(4);
	forme[1]=new Rectangle(2,4);
	for(int i=0;i<forme.length;i++) {
		forme[i].afficherType();
		
		if(forme[i] instanceof Cercle) {
		Cercle c=(Cercle) forme[i];
		System.out.println("rayon : ["+c.getRayon()+"]");
		}
		else if(forme[i] instanceof Rectangle) {
			Rectangle r=(Rectangle) forme[i];
			System.out.println("Longueur: ["+r.getLongueur()+"] , Largeur: ["+r.getLargeur()+"]");
		}
		
		System.out.println("Air: ["+forme[i].calculerAir()+"]");
	}
	testerCast();
		
	}
	public static void testerCast() {
		Cercle c1=new Cercle(3);
		Forme f=c1;
		if(f instanceof Cercle) {
		Cercle c2=(Cercle) f;
			 System.out.println("Downcast réussi");
		}else {
			System.out.println("Downcast échoué");
		}
		Rectangle r=(Rectangle) f;//erreur
	}
	}
