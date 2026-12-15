package org.sebsy.banque.modele;

public class CompteCourant extends Compte {
    private final double decouvert;

    public CompteCourant(String numero, Titulaire titulaire, double soldeInitial, double decouvert) {
        if (decouvert < 0) {
            throw new IllegalArgumentException("découvert négatif interdit : " + decouvert);
        }
        super(numero, titulaire, soldeInitial);
        this.decouvert = decouvert;
    }

    @Override
    public void retirer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant de retrait invalide : " + montant);
        }
        if (getSolde() - montant < -decouvert) {
            throw new IllegalStateException("Découvert dépassé");
        }
        debiter(montant);
    }

    @Override
    public String toString() {
        return super.toString() + " · découvert " + decouvert;
    }
}
