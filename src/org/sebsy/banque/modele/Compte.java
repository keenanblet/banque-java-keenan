package org.sebsy.banque.modele;

public class Compte {
    private final String numero;
    private final Titulaire titulaire;
    private double solde;

    public Compte(String numero, Titulaire titulaire) {
        this(numero, titulaire, 0.0);
    }

    public Compte(String numero, Titulaire titulaire, double soldeInitial) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("numéro de compte obligatoire");
        }
        if (titulaire == null) {
            throw new IllegalArgumentException("titulaire obligatoire");
        }
        if (soldeInitial < 0) {
            throw new IllegalArgumentException("solde initial négatif interdit : " + soldeInitial);
        }
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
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

    public void deposer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant de dépôt invalide : " + montant);
        }
        solde = solde + montant;
    }

    public void retirer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant de retrait invalide : " + montant);
        }
        if (montant > solde) {
            throw new IllegalArgumentException("solde insuffisant : " + solde);
        }
        debiter(montant);
    }

    // protected et pas public : debiter retire sans aucun contrôle. Seules les classes filles
    // (CompteCourant, qui a sa propre règle de découvert) doivent pouvoir s'en servir, après avoir
    // appliqué leur règle. Si elle était public, n'importe quel code pourrait vider le compte
    // en contournant les refus de retirer.
    protected void debiter(double montant) {
        solde = solde - montant;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Compte)) {
            return false;
        }
        Compte autre = (Compte) o;
        return numero.equals(autre.numero);
    }

    @Override
    public int hashCode() {
        return numero.hashCode();
    }

    @Override
    public String toString() {
        return numero + " : " + solde + " EUR";
    }
}
