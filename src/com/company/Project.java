package com.company;

public class Project {
private String nomProjet;
private Developer[] equipe;
private int nombreDeveloppeurs;
public Project(String nomProjet) {
	this.nomProjet = nomProjet;
	this.equipe = new Developer[5];
	this.nombreDeveloppeurs = 0;
}
public void ajouterDeveloper(Developer dev) {
	if(this.nombreDeveloppeurs<5) {
		this.equipe[nombreDeveloppeurs++]=dev;
	}else {
		System.out.println("pas d'espace pour un autre developeur");
	}
}
public void afficherEquipe() {
	System.out.println(this.nomProjet);
	for(int i=0;i<nombreDeveloppeurs;i++) {
		System.out.println("developeur "+(i+1)+" : "+equipe[i].getNom());
	}
}

}
