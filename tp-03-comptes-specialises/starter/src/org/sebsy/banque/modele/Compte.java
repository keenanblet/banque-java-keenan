package org.sebsy.banque.modele;

/**
 * The account of TP 2 at the end of its core steps, for whoever did not finish it: a number,
 * a holder, and a balance that never goes below zero. TP 3 makes two kinds of account inherit
 * from it.
 */
public class Compte {
    private final String numero;
    private final Titulaire titulaire;
    private double solde;

    public Compte(String numero, Titulaire titulaire) {
        this(numero, titulaire, 0.0);
    }

    // The most complete constructor does the work; the others delegate, so the rules
    // below exist in one place only.
    public Compte(String numero, Titulaire titulaire, double soldeInitial) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("numéro obligatoire");
        }
        if (titulaire == null) {
            throw new IllegalArgumentException("titulaire obligatoire");
        }
        if (soldeInitial < 0) {
            throw new IllegalArgumentException("solde initial négatif : " + soldeInitial);
        }
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    public void deposer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("dépôt refusé : " + montant);
        }
        solde += montant;
    }

    public void retirer(double montant) {
        // montant <= 0 first: a negative withdrawal would otherwise credit the account.
        if (montant <= 0 || montant > solde) {
            throw new IllegalArgumentException("retrait refusé : " + montant);
        }
        // TODO: TP 3, étape 2 — déléguer cette écriture à une méthode protected debiter(double)
        solde -= montant;
    }

    public String getNumero() {
        return numero;
    }

    public Titulaire getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    @Override
    public String toString() {
        return numero + " : " + solde + " EUR";
    }
}
