# TP 03 — Des comptes qui se spécialisent

> Module *Java · Programmation objet* · Séance 2 · Durée estimée : **1h45** · Niveau : débutant

## Objectifs d'apprentissage

À l'issue de ce TP, vous êtes capable de :

- faire hériter deux classes d'une classe existante sans recopier une ligne de son code ;
- appeler le constructeur parent avec `super(…)`, et valider un argument avant cet appel ;
- redéfinir une méthode avec `@Override`, et réutiliser la version de la classe parente ;
- parcourir un tableau d'objets de classes différentes sans tester leur classe ;
- en approfondissement : expliquer pourquoi `equals(Compte)` ne redéfinit pas `equals`, et le
  corriger.

## Contexte

La banque vend un compte courant, qui peut passer sous zéro jusqu'à un découvert autorisé, et un
livret d'épargne, qui ne le peut pas mais rapporte des intérêts. Ce TP les écrit comme des
**sortes de** `Compte` : votre `Compte` du TP 02 garde seul la règle du solde.

## Prérequis

- JDK 25 (25.0.5 ou plus récent) : la validation avant `super(…)` n'existe pas avant Java 25.
- Votre projet `banque` du TP 02 (socle), avec le `toString` de l'étape 17. S'il ne compile pas,
  partez du `starter/` de l'archive de ce TP : l'état du socle du TP 02, soit `AdressePostale`,
  `Titulaire` et `Compte`, et un `Main` minimal.
- Le cours de la partie 3 : `extends`, `super(…)`, `@Override`, `Object`, `equals` et `hashCode`.

Compilation et exécution comme aux TP précédents, depuis la racine du projet :
`javac -d out -sourcepath src src/org/sebsy/banque/app/<Classe>.java`, puis
`java -cp out org.sebsy.banque.app.<Classe>`.

## Instructions

Faites le socle d'abord. L'approfondissement est pour qui a fini ; une étape garde son numéro
d'une section à l'autre. Le socle saute donc l'étape 7.

`NOTES.md`, comme aux TP 01 et 02 : une **prédiction avant d'exécuter**, puis ce que vous avez
observé. L'approfondissement contient un piège : vous le reconnaîtrez en lisant ce que votre
programme affiche.
Committez à la fin du socle, puis à la fin de l'approfondissement.

### Socle

**La porte que `Compte` ouvre à ses filles**

1. Ajoutez à `Compte` une méthode `protected void debiter(double montant)`, qui retire le montant
   du solde **sans aucun contrôle**.
2. Réécrivez `retirer` : il garde ses deux refus du TP 02, puis appelle `debiter`. Le champ `solde`
   reste `private`.
3. Écrivez en commentaire, au-dessus de `debiter`, pourquoi cette méthode est `protected` et pas
   `public`.

**Le livret d'épargne**

4. Écrivez `CompteEpargne extends Compte` dans `org.sebsy.banque.modele`, avec un champ
   `private final double taux` et un constructeur
   `CompteEpargne(String numero, Titulaire titulaire, double soldeInitial, double taux)`. Pour
   l'instant, ce constructeur ne contient que `this.taux = taux;`.
5. **Prédiction.** Compile-t-il ? Écrivez votre réponse, compilez, recopiez le message complet, et
   dites quel appel `javac` a cherché sans le trouver.
6. Ajoutez l'appel `super(numero, titulaire, soldeInitial)`, et **avant lui** un test qui refuse un
   taux négatif par une `IllegalArgumentException`. Compilez.
8. Écrivez `appliquerInterets()`, qui dépose sur le livret le solde multiplié par le taux.

**Le compte courant**

9. Écrivez `CompteCourant extends Compte`, avec un champ `private final double decouvert` et un
   constructeur `CompteCourant(String numero, Titulaire titulaire, double soldeInitial, double decouvert)`
   qui refuse un découvert négatif avant `super(…)`.
10. Redéfinissez `retirer` dans `CompteCourant`, annoté `@Override`. Il refuse un montant inférieur
    ou égal à zéro (`IllegalArgumentException`), et un retrait qui ferait passer le solde sous
    `-decouvert` (`IllegalStateException("Découvert dépassé")`). Sinon, il appelle `debiter`.
11. Redéfinissez `toString` dans les deux classes en réutilisant `super.toString()` :
    `FR-002 : -30.0 EUR · découvert 100.0` pour le compte courant, et pour le livret le solde suivi
    de ` · taux `, de `taux * 100` et de ` %`. Affichez `taux * 100` tel quel, sans arrondi ni
    mise en forme.

<details>
<summary>Indice : comment CompteCourant lit-il le solde ?</summary>

`solde` est `private` dans `Compte` : il existe dans l'objet, mais `CompteCourant` n'y accède pas.
Elle passe par `getSolde()`, comme n'importe quel autre code.
</details>

**Un tableau, trois comportements**

12. Dans `org.sebsy.banque.app`, écrivez `DemoHeritage`. Son `main` crée un tableau `Compte[]` de
    trois comptes : un `Compte` à `150.0`, un `CompteCourant` à `20.0` avec `100.0` de découvert,
    un `CompteEpargne` à `1250.0` au taux de `0.035`.
13. **Prédiction.** Une boucle va appeler `retirer(50)` sur chaque compte puis l'afficher. Écrivez
    les trois lignes attendues dans `NOTES.md`. Écrivez la boucle **sans** `instanceof` ni cast,
    exécutez, recopiez la sortie, et expliquez chaque écart avec votre prédiction.
14. Appelez `appliquerInterets()` sur le livret, puis affichez-le. Recopiez la ligne. Que pensez-vous
    du taux affiché ? Écrivez en deux phrases d'où vient ce chiffre ; vous ne le corrigez pas dans
    ce TP.

### Approfondissement

**Avant `super(…)`**

7. **Prédiction.** Ajoutez, avant `super(…)` dans le constructeur de `CompteEpargne`, la ligne
   `IO.println("création de " + this);`. Compile-t-elle ? Prédiction, compilation, message
   recopié. Retirez-la.

**Le livret vide**

15. Créez un **second** livret, à `0.0`, et appelez `appliquerInterets()` dessus. Recopiez ce qui
    se passe, expliquez-le, puis corrigez `appliquerInterets` pour qu'un livret vide ne rapporte
    rien sans erreur. Vous ne modifiez ni `deposer` ni sa règle.

**Le `equals` qui ne redéfinit rien**

16. Ajoutez à `Compte` une méthode, **sans** `@Override` :

    ```java
    public boolean equals(Compte autre) {
        return numero.equals(autre.numero);
    }
    ```

17. Dans `DemoHeritage`, créez deux comptes `a` et `b` de même numéro, puis `Object o = b;`.
    **Prédiction** : qu'affichent `a.equals(b)`, `a.equals(o)` et `List.of(a).contains(b)` ? Écrivez
    les trois valeurs, exécutez, recopiez. `List.of(a)` (séance 4, `import java.util.List;`) crée
    une liste qui contient `a`, et `contains(b)` y cherche un élément égal à `b`.
18. Ajoutez `@Override` au-dessus de votre `equals(Compte)`. Compilez, recopiez le message, et
    expliquez en une phrase ce que `@Override` a trouvé.
19. Remplacez-le par une vraie redéfinition, `public boolean equals(Object o)`, annotée `@Override`,
    et ajoutez `hashCode()` qui rend `numero.hashCode()`. Relancez : les trois lignes de l'étape 17
    doivent afficher `true`.

<details>
<summary>Indice : écrire equals(Object)</summary>

Le paramètre est un `Object` : vérifiez d'abord que c'est bien un `Compte` avec
`o instanceof Compte`, puis convertissez-le avec `(Compte) o` pour lire son numéro. Le cast est vu
en partie 4, et la séance 3 montrera une forme plus courte. `hashCode` est détaillé en séance 4 :
retenez pour l'instant que deux objets égaux doivent avoir le même.
</details>

## Livrables

- Le projet `banque`, commité à la fin du socle et à la fin de l'approfondissement : `Compte` avec
  `debiter`, `CompteEpargne`, `CompteCourant`, `DemoHeritage` ; `equals(Object)` et `hashCode` en
  approfondissement.
- `NOTES.md`, socle : le message de l'étape 5, la prédiction et la sortie de l'étape 13, la ligne de
  l'étape 14, et vos explications.
- `NOTES.md`, approfondissement : le message de l'étape 7, ce qui se passe à l'étape 15, la
  prédiction et la sortie de l'étape 17, le message de l'étape 18, et vos explications.
- Critère de « terminé » du socle :
  - `CompteEpargne` et `CompteCourant` ne redéclarent ni `numero`, ni `titulaire`, ni `solde`, et
    `solde` est toujours `private` dans `Compte` ;
  - la boucle de `DemoHeritage` ne contient ni `instanceof` ni cast.
- Critère de « terminé » de l'approfondissement :
  - un livret à `0.0` accepte `appliquerInterets()` sans exception ;
  - les trois lignes de l'étape 17 affichent `true`.

## Pour aller plus loin (optionnel)

- Ajoutez à `Compte` une méthode `public Compte copier()`, et redéfinissez-la dans `CompteEpargne`
  avec le type de retour `CompteEpargne`. `javac` l'accepte-t-il ? Pourquoi ?
- Déclarez `getNumero()` `final` dans `Compte`, puis essayez de la redéfinir dans `CompteCourant`.
  Recopiez le message.
