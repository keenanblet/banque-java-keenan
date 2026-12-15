package org.sebsy.banque.app;

import org.sebsy.banque.modele.Compte;
import org.sebsy.banque.modele.CompteCourant;
import org.sebsy.banque.modele.CompteEpargne;
import org.sebsy.banque.modele.Titulaire;

import java.util.List;

import static java.lang.IO.println;

public class DemoHeritage {
    static void main() {
        Titulaire t = new Titulaire("Diallo", "Awa", null);

        CompteEpargne livret = new CompteEpargne("FR-003", t, 1250.0, 0.035);
        Compte[] comptes = {
                new Compte("FR-001", t, 150.0),
                new CompteCourant("FR-002", t, 20.0, 100.0),
                livret
        };

        // Étape 13 : aucune instanceof, aucun cast
        for (Compte c : comptes) {
            c.retirer(50);
            println(c);
        }

        // Étape 14
        livret.appliquerInterets();
        println(livret);

        // Étape 15 : livret vide
        CompteEpargne livretVide = new CompteEpargne("FR-004", t, 0.0, 0.035);
        livretVide.appliquerInterets();
        println(livretVide);

        // Étape 17 : equals
        Compte a = new Compte("FR-010", t, 10.0);
        Compte b = new Compte("FR-010", t, 99.0);
        Object o = b;
        println(a.equals(b));
        println(a.equals(o));
        println(List.of(a).contains(b));
    }
}
