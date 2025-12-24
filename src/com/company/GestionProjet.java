package com.company;

public class GestionProjet {

	public static void main(String[] args) {
		Developer dev1=new Developer("abdo");
		Developer dev2=new Developer("saad");
		Developer dev3=new Developer("ahmed");
		Project projet=new Project("TecComp");
		projet.ajouterDeveloper(dev1);
		projet.ajouterDeveloper(dev2);
		projet.ajouterDeveloper(dev3);
		projet.afficherEquipe(); 
	}

}
