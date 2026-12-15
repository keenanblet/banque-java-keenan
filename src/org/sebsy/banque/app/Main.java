package org.sebsy.banque.app;
import org.sebsy.banque.modele.AdressePostale;
import org.sebsy.banque.modele.Titulaire;

import static java.lang.IO.println;

public class Main {
    static void main() {
        AdressePostale adresse1 = new AdressePostale(12, "Rue des hirondelles", "44200", "Nantes");
        AdressePostale adresse2 = new AdressePostale(2, "Rue des Oiseaux", "44200", "Nantes");

        Titulaire t1 = new Titulaire("Diallo", "Awa", adresse1);
        Titulaire t2 = new Titulaire("Girafe", "Ambre", adresse1);
        Titulaire t3 = new Titulaire("Zebre", "Kilyan", adresse2);

        afficher(t1);
        afficher(t2);
        afficher(t3);

        Titulaire t5 = new Titulaire("Martin", "Lucas", null);

        afficher(t5);
    }
    static void afficher(Titulaire t) {
        AdressePostale a = t.getAdresse();
        if (a != null) {
            println("Bonjour " + t.getPrenom() + " Votre adresse est : " + a.getNumero() + a.getRue() + a.getCodePostal() + a.getVille());
        } else {
            println("Bonjour " + t.getPrenom());
        }
    }
}
