package com.garage;

public class GarageTest {

	public static void main(String[] args) {
		Voiture v1=new Voiture("Peugeot","208",2021,4);
		Moto m1=new Moto("Yamaha","mt07",2025,2);
		v1.afficherDetails();
		m1.afficherDetails();
	}

}
