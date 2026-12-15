package org.sebsy.banque.modele;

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
}
