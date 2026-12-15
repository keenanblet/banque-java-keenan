package org.sebsy.banque.modele;

public class CompteEpargne extends Compte {
    private final double taux;

    public CompteEpargne(String numero, Titulaire titulaire, double soldeInitial, double taux) {
        if (taux < 0) {
            throw new IllegalArgumentException("taux négatif interdit : " + taux);
        }
        super(numero, titulaire, soldeInitial);
        this.taux = taux;
    }

    public void appliquerInterets() {
        double interets = getSolde() * taux;
        if (interets > 0) {
            deposer(interets);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " · taux " + taux * 100 + " %";
    }
}
