package com.systeme;

public class Utilisateur implements Notifiable {

	private String nom;
	private String email;
	
	public Utilisateur(String nom, String email) {
		this.nom = nom;
		this.email = email;
	}
	public void recevoirNotification(String message) {
		System.out.println("[Utilisateur: ["+nom+"]] a recu une notification: '["+message+"]'");
	}
	public String getNom() {
		return nom;
	}
	public String getEmail() {
		return email;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String toString() {
		return "Utilisateur [nom=" + nom + ", email=" + email + "]";
	}
	
}
