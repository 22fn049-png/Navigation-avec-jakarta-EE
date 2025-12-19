package com.jakartaudbl.bienvenue;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class NavigationBean {

    // Bouton "À propos"
    public String voirApropos() {
        return "a_propos?faces-redirect=true";
    }

    // Bouton "Ajouter"
    public String allerAjouter() {
        return "lieu?faces-redirect=true";
    }

    // Bouton "Visiter" (tu peux créer une page visiter.xhtml plus tard)
    public String allerVisiter() {
        return "visiter?faces-redirect=true";
    }
}
