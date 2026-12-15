package org.sebsy.banque.app;

import org.sebsy.banque.modele.Compte;
import org.sebsy.banque.modele.Titulaire;

import static java.lang.IO.println;

public class Refus {
    static void main(String[] args) {
        Titulaire t = new Titulaire("Diallo", "Awa", null);
        Compte c = new Compte("FR-001", t, 100.0);

        String choix = args.length > 0 ? args[0] : "";

        switch (choix) {
            case "decouvert" -> c.retirer(500);
            case "negatif" -> c.retirer(-20);
            case "depot" -> c.deposer(0);
            case "solde" -> new Compte("FR-002", t, -5);
            default -> println("Usage : java -cp out org.sebsy.banque.app.Refus decouvert|negatif|depot|solde");
        }

        println(c);
    }
}
