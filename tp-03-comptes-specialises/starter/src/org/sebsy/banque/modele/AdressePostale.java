package org.sebsy.banque.modele;

/**
 * A postal address, closed since TP 2: built complete, never modified afterwards.
 * Moving house means building a new address, not editing the shared one (see TP 1, step 12).
 */
public class AdressePostale {
    private final int numero;
    private final String rue;
    private final String codePostal;
    private final String ville;

    public AdressePostale(int numero, String rue, String codePostal, String ville) {
        this.numero = numero;
        this.rue = rue;
        this.codePostal = codePostal;
        this.ville = ville;
    }

    public int getNumero() {
        return numero;
    }

    public String getRue() {
        return rue;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public String getVille() {
        return ville;
    }

    @Override
    public String toString() {
        return numero + " " + rue + " " + codePostal + " " + ville;
    }
}
