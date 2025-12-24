package com.garage;

public class Moto extends Vehicule {
private int cylindree;

public Moto(String ma, String mo, int an,int cyl) {
	super(ma, mo, an);
	this.cylindree=cyl;
}
public void afficherDetails() {
	System.out.println("info moto");
	super.afficherDetails();
	System.out.println("Cylindree : ["+cylindree+"]");
}

}
