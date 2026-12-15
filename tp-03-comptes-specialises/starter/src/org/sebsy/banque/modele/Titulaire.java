package org.sebsy.banque.modele;

public class Titulaire {
    private final String nom;
    private final String prenom;
    private final AdressePostale adresse;

    public Titulaire(String nom, String prenom, AdressePostale adresse) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("nom obligatoire");
        }
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public AdressePostale getAdresse() {
        return adresse;
    }

    @Override
    public String toString() {
        return prenom + " " + nom;
    }
}
