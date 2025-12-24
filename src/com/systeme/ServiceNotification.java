package com.systeme;

public class ServiceNotification implements ObservateurEvenement {

	private String typeService;

	public ServiceNotification(String typeService) {
		this.typeService = typeService;
	}
	public void mettreAJour(String evenement, Object donnees) {
		if(this.typeService=="EmailSender") {
			System.out.println("[Service Email]: Envoi d'un email pour l'événement '["+evenement+"]'");
			if(donnees instanceof Utilisateur) {
				((Utilisateur)donnees).recevoirNotification("Message spécifique pour l'e-mail lié à l'événement " + evenement);
			}
		}else if(this.typeService=="SMSSender") {
			System.out.println("[Service SMS]: Envoi d'un SMS pour l'événement '["+evenement+"]'");
			if (donnees instanceof Utilisateur) { 
				((Utilisateur)donnees).recevoirNotification("Message spécifique pour leSMS lié à l'événement " + evenement); }
		}else {
			System.out.println("typeService non reconnue");
		}
	}
	
}
