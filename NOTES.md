# TP 1
6. le main ne peut pas compiler car les variables dans adressespostales ne sotn pas accessibles, car pas dans le même package.

Error :
PS C:\Users\Hugo Blet\Desktop\Ecole_EPSI\EPSI\B2\Langage Java - Les fondamentaux\banque> javac -d out -sourcepath src src/org/sebsy/banque/app/Main.java
src\org\sebsy\banque\app\Main.java:7: error: numero is not public in AdressePostale; cannot be accessed from outside package
siege.numero = 12;
^
src\org\sebsy\banque\app\Main.java:8: error: ville is not public in AdressePostale; cannot be accessed from outside package
siege.ville = "Nantes";
^
10 :
PS C:\Users\Hugo Blet\Desktop\Ecole_EPSI\EPSI\B2\Langage Java - Les fondamentaux\banque> java -cp out org.sebsy.banque.app.Main
Bonjour Awa Votre adresse est : 2Rue des Oiseaux44200Nantes
Bonjour Ambre Votre adresse est : 2Rue des Oiseaux44200Nantes
Bonjour Kilyan Votre adresse est : 0nullnullnull
PS C:\Users\Hugo Blet\Desktop\Ecole_EPSI\EPSI\B2\Langage Java - Les fondamentaux\banque> 

j'ai 2 adresses créees et 3 clients

11: il va afficher le nouveau, alias remplace la donnée dans le stockage.

Pour moi ca va modifier l'autre adresse car on pointe sur la meme donnée donc elel va se mdofi pour les deux.


15 : Je pense que c va créer une erreur car l'adresse doit etre rempli

PS C:\Users\Hugo Blet\Desktop\Ecole_EPSI\EPSI\B2\Langage Java - Les fondamentaux\banque> java -cp out org.sebsy.banque.app.Main
Bonjour Awa Votre adresse est : 2Rue des Oiseaux44200Nantes
Bonjour Ambre Votre adresse est : 2Rue des Oiseaux44200Nantes
Bonjour Kilyan Votre adresse est : 0nullnullnull
Ibrahima
Bonjour Ibrahima Votre adresse est : 2rue Victor Hugo44200Nantes
Exception in thread "main" java.lang.NullPointerException: Cannot read field "numero" because "t.adresse" is null
at org.sebsy.banque.app.Main.afficher(Main.java:58)
at org.sebsy.banque.app.Main.main(Main.java:55)

Le souci c'est lors de l'appel de l'affichage on demande forcément l'adresse.

17 : Exception in thread "main" java.lang.NullPointerException: Cannot read field "numero" because "t.adresse" is null

Je ne vois aucune différence.

# TP 2

## 3. Compiler l'ancien Main avec les classes fermées

PS C:\Users\Hugo Blet\Desktop\Ecole_EPSI\EPSI\B2\Langage Java - Les fondamentaux\banque> javac -d out -sourcepath src src/org/sebsy/banque/app/Main.java

Forme 1 — le constructeur sans argument n'existe plus :
```
src\org\sebsy\banque\app\Main.java:9: error: constructor AdressePostale in class AdressePostale cannot be applied to given types;
        AdressePostale adresse1 = new AdressePostale();
                                  ^
  required: int,String,String,String
  found:    no arguments
  reason: actual and formal argument lists differ in length
```

Forme 2 — le champ est private :
```
src\org\sebsy\banque\app\Main.java:10: error: numero has private access in AdressePostale
        adresse1.numero = 12;
                ^
```

Main réécrit avec les constructeurs et les accesseurs (étapes 11 à 13 du TP 01 supprimées) :
```
PS C:\Users\Hugo Blet\Desktop\Ecole_EPSI\EPSI\B2\Langage Java - Les fondamentaux\banque> java -cp out org.sebsy.banque.app.Main
Bonjour Awa Votre adresse est : 12Rue des hirondelles44200Nantes
Bonjour Ambre Votre adresse est : 12Rue des hirondelles44200Nantes
Bonjour Kilyan Votre adresse est : 2Rue des Oiseaux44200Nantes
Bonjour Lucas
```

5. `Compte c = new Compte();` compile : Java fournit le constructeur par défaut.

6. Prédiction : oui, ça compile encore.
Raté :
```
src\org\sebsy\banque\app\TestCompte.java:7: error: constructor Compte in class Compte cannot be applied to given types;
        Compte c = new Compte();
                   ^
  required: String,Titulaire
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```
Dès qu'on écrit un constructeur, Java ne donne plus le constructeur par défaut.

7. Prédiction : même message.
Raté, le message change :
```
src\org\sebsy\banque\app\TestCompte.java:7: error: no suitable constructor found for Compte(no arguments)
        Compte c = new Compte();
                   ^
    constructor Compte.Compte(String,Titulaire) is not applicable
      (actual and formal argument lists differ in length)
    constructor Compte.Compte(String,Titulaire,double) is not applicable
      (actual and formal argument lists differ in length)
1 error
```
Il y a deux constructeurs, donc javac les liste tous les deux.

8. TestCompte supprimé.

9. Prédiction : non, `this(…)` doit être la première ligne.
Raté : ça compile, aucun message. Depuis Java 25 on peut mettre du code avant `this(…)` s'il ne touche pas à l'objet.

10. Prédiction : ça compile aussi.
Raté :
```
src\org\sebsy\banque\modele\Compte.java:9: error: cannot reference solde before supertype constructor has been called
        IO.println("solde avant : " + solde);
                                      ^
1 error
```
`numero` est un paramètre, alors que `solde` est un champ de l'objet pas encore construit. Ligne retirée.

11 à 13. Faits dans `Compte`.

14. Prédiction : le solde passe à 120.0 car retirer(-20) ajoute 20.
Observé : FR-001 : 120.0 EUR, donc j'ai corrigé retirer pour refuser un montant <= 0.

15. negatif :
```
Exception in thread "main" java.lang.IllegalArgumentException: montant de retrait invalide : -20.0
	at org.sebsy.banque.modele.Compte.retirer(Compte.java:48)
	at org.sebsy.banque.app.Refus.main(Refus.java:17)
```
La ligne `Compte.retirer(Compte.java:48)` pointe vers mon test de refus.

solde :
```
Exception in thread "main" java.lang.IllegalArgumentException: solde initial négatif interdit : -5.0
	at org.sebsy.banque.modele.Compte.<init>(Compte.java:20)
	at org.sebsy.banque.app.Refus.main(Refus.java:19)
```
La ligne `Compte.<init>(Compte.java:20)` pointe vers mon test, et `<init>` veut dire que l'erreur vient du constructeur.

16. Prédiction : ça affiche `FR-001`.
Raté :
```
org.sebsy.banque.modele.Compte@7344699f
```
Nom complet de la classe + `@` + hashcode en hexa. `toString` rétabli.

17. Prédiction : `FR-001 : 150.0 EUR`.
Observé :
```
FR-001 : 150.0 EUR
```

# TP 3

## Socle

1 à 3. `debiter` ajoutée dans `Compte`, `protected` : elle retire sans contrôle, donc seules les classes filles doivent pouvoir l'appeler après avoir appliqué leur propre règle. En `public`, n'importe qui pourrait contourner les refus de `retirer`. `retirer` garde ses deux refus puis appelle `debiter`, `solde` reste `private`.

5. Prédiction : non, ça ne compile pas, il manque l'appel au constructeur parent.
Observé :
```
src\org\sebsy\banque\modele\CompteEpargne.java:6: error: no suitable constructor found for Compte(no arguments)
    public CompteEpargne(String numero, Titulaire titulaire, double soldeInitial, double taux) {
                                                                                               ^
    constructor Compte.Compte(String,Titulaire) is not applicable
      (actual and formal argument lists differ in length)
    constructor Compte.Compte(String,Titulaire,double) is not applicable
      (actual and formal argument lists differ in length)
1 error
```
Sans `super(…)` écrit, javac ajoute tout seul un appel `super()` sans argument. Il a donc cherché `Compte()`, qui n'existe pas (on n'a que `Compte(String,Titulaire)` et `Compte(String,Titulaire,double)`).

6. Test `taux < 0` → `IllegalArgumentException`, placé avant `super(numero, titulaire, soldeInitial)`. Compile (Java 25).

8. `appliquerInterets()` fait `deposer(getSolde() * taux)`.

9 à 11. `CompteCourant` écrit, `retirer` redéfini avec `@Override`, `toString` des deux classes avec `super.toString()`. Le solde est lu par `getSolde()` car `solde` est `private` dans `Compte`.

13. Prédiction :
```
FR-001 : 100.0 EUR
FR-002 : -30.0 EUR · découvert 100.0
FR-003 : 1200.0 EUR · taux 3.5 %
```
Observé :
```
FR-001 : 100.0 EUR
FR-002 : -30.0 EUR · découvert 100.0
FR-003 : 1200.0 EUR · taux 3.5000000000000004 %
```
Les deux premières lignes sont bonnes : la même ligne `c.retirer(50)` appelle la version de `Compte` pour le compte simple et la version redéfinie de `CompteCourant` pour le courant (qui accepte de passer à -30 car le découvert est de 100). Java choisit la méthode selon le vrai type de l'objet, pas selon le type de la variable (`Compte`). Le livret n'a pas redéfini `retirer`, il utilise celle de `Compte`. Seul écart : le taux affiché `3.5000000000000004` au lieu de `3.5`.

14. Observé :
```
FR-003 : 1242.0 EUR · taux 3.5000000000000004 %
```
Le taux n'est pas "propre". Un `double` est stocké en binaire et 0.035 ne peut pas s'écrire exactement en binaire, c'est une valeur approchée. En le multipliant par 100, l'erreur d'arrondi devient visible à l'affichage.

## Approfondissement

7. Prédiction : non, on ne peut pas utiliser l'objet avant que `super(…)` l'ait construit.
Observé :
```
src\org\sebsy\banque\modele\CompteEpargne.java:10: error: cannot reference this before supertype constructor has been called
        IO.println("création de " + this);
                                    ^
1 error
```
Avant `super(…)` on peut tester les paramètres, mais pas toucher à `this` : la partie `Compte` de l'objet n'existe pas encore. Ligne retirée.

15. Prédiction : exception, car les intérêts valent 0 et `deposer` refuse 0.
Observé :
```
Exception in thread "main" java.lang.IllegalArgumentException: montant de dépôt invalide : 0.0
	at org.sebsy.banque.modele.Compte.deposer(Compte.java:41)
	at org.sebsy.banque.modele.CompteEpargne.appliquerInterets(CompteEpargne.java:15)
	at org.sebsy.banque.app.DemoHeritage.main(DemoHeritage.java:33)
```
0.0 × 0.035 = 0.0, et `deposer` refuse un montant `<= 0`. Correction dans `appliquerInterets` : on calcule les intérêts et on ne dépose que s'ils sont `> 0`. `deposer` n'est pas modifié. Résultat :
```
FR-004 : 0.0 EUR · taux 3.5000000000000004 %
```

17. Prédiction : `true`, `true`, `true`.
Observé :
```
true
false
false
```
`a.equals(b)` : `b` est déclaré `Compte`, Java choisit `equals(Compte)` → `true`.
`a.equals(o)` : `o` est déclaré `Object`, Java choisit `equals(Object)` hérité de `Object`, qui compare les adresses mémoire → `false`.
`List.of(a).contains(b)` : la liste appelle `equals(Object)`, donc pareil → `false`.
Mon `equals(Compte)` est une **surcharge** (nouvelle méthode, autre paramètre), pas une **redéfinition**.

18. Observé :
```
src\org\sebsy\banque\modele\Compte.java:64: error: method does not override or implement a method from a supertype
    @Override
    ^
1 error
```
`@Override` a vérifié qu'il n'existe aucune méthode `equals(Compte)` dans `Object` (seulement `equals(Object)`), donc ma méthode ne redéfinit rien.

19. Remplacé par `equals(Object o)` avec `@Override` (`instanceof Compte` puis cast `(Compte) o`) et `hashCode()` qui rend `numero.hashCode()`. Observé :
```
true
true
true
```
