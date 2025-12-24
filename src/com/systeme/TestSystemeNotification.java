package com.systeme;

public class TestSystemeNotification {

	public static void main(String[] args) {
		Utilisateur alice = new Utilisateur("Alice", "alice@example.com");
		Utilisateur bob = new Utilisateur("Bob", "bob@example.com");
		ServiceNotification email=new ServiceNotification("EmailSender");
		ServiceNotification sms=new ServiceNotification("SMSSender");
		SystemeSurveillance systemeSecurite= new SystemeSurveillance("SystemeSecuritePrincipale");
		systemeSecurite.ajouterObservateur(email);
		systemeSecurite.ajouterObservateur(sms);
		systemeSecurite.notifierObservateurs("alerteCritique", alice);
		systemeSecurite.notifierObservateurs("nouvelleCommande",bob);
	}

}
