package org.sebsy.banque.app;

import org.sebsy.banque.modele.AdressePostale;
import org.sebsy.banque.modele.Compte;
import org.sebsy.banque.modele.Titulaire;

public class Main {

    public static void main(String[] args) {
        Titulaire awa = new Titulaire("Diallo", "Awa", new AdressePostale(12, "rue Racine", "44000", "Nantes"));
        Compte courant = new Compte("FR-001", awa, 150.0);
        courant.deposer(50);
        courant.retirer(120);
        IO.println(courant);
    }
}
