package com.jakartaudbl.bienvenue;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("lieuBean")  // C'est important : le nom doit correspondre à #{lieuBean}
@RequestScoped
public class LieuBean {

    private String nom;
    private String description;
    private String latitude;
    private String longitude;

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLatitude() { return latitude; }
    public void setLatitude(String latitude) { this.latitude = latitude; }

    public String getLongitude() { return longitude; }
    public void setLongitude(String longitude) { this.longitude = longitude; }

    // Méthode appelée par le bouton Ajouter
    public String ajouterLieu() {
        // Ici tu peux ajouter du code pour enregistrer le lieu
        System.out.println("Lieu ajouté : " + nom + ", " + description + ", " + latitude + ", " + longitude);
        // Retourne la même page ou home
        return "home?faces-redirect=true";
    }
}
