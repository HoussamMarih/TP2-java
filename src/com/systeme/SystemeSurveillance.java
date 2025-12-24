package com.systeme;
import java.util.List;
import java.util.ArrayList;

public class SystemeSurveillance implements SujetEvenement {

	private String nomSysteme;
	private List<ObservateurEvenement>observateurs;
	public SystemeSurveillance(String nomSysteme) {
		this.nomSysteme = nomSysteme;
		this.observateurs = new ArrayList<>();
	}
	public void ajouterObservateur(ObservateurEvenement o) {
        observateurs.add(o);
        System.out.println("ajout avec succes");
    }
	public void retirerObservateur(ObservateurEvenement o) {
        observateurs.remove(o);
        System.out.println("retirer avec succes");
    }
	public void notifierObservateurs(String evenement, Object donnees) {
        for (ObservateurEvenement obs : observateurs) {
            obs.mettreAJour(evenement, donnees);
        }
        System.out.println("[Systeme " + nomSysteme + "] : les observateurs sont notifiés.");
	}
}
