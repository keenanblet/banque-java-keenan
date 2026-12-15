# TP 02 — Le compte qui dit non

> Module *Java · Programmation objet* · Séance 1 · Durée estimée : **2h15** · Niveau : débutant

## Objectifs d'apprentissage

À l'issue de ce TP, vous êtes capable de :

- écrire des constructeurs qui refusent un objet invalide, et les chaîner par `this(…)` pour que la
  règle n'existe qu'à un endroit ;
- fermer les champs d'une classe et n'exposer que les opérations dont le métier a besoin ;
- en approfondissement : distinguer un membre `static`, partagé par la classe, d'un membre
  d'instance, et prouver, sortie à l'appui, que Java passe une référence par valeur.

## Contexte

Au TP 01, n'importe quel code pouvait écrire n'importe quoi dans un titulaire. Ce TP écrit le
`Compte` de la banque : il naît valide, son solde ne bouge que par un dépôt ou un retrait qui
vérifient avant d'écrire, et il ne passe jamais sous zéro.

## Prérequis

- JDK 25 (25.0.5 ou plus récent) et IntelliJ IDEA, comme au TP 01.
- Le projet `banque` du TP 01, avec `AdressePostale`, `Titulaire` et `Main` (socle).
- Le cours de la partie 2 : constructeurs, `this`, invariants, `private`, `static`, `toString`,
  passage par valeur.
- La compilation en ligne de commande du TP 01, depuis la racine du projet :
  `javac -d out -sourcepath src src/org/sebsy/banque/app/<Classe>.java`, puis
  `java -cp out org.sebsy.banque.app.<Classe>`.

Les exceptions ne sont que **lancées** dans ce TP (`throw new IllegalArgumentException(…)`) : les
rattraper est le sujet de la séance 3. Une exception lancée arrête donc le programme, et vous lirez
sa trace. Le solde est un `double` jusqu'à la séance 3.

## Instructions

Faites le socle d'abord. L'approfondissement est pour qui a fini ; une étape garde son numéro
d'une section à l'autre. Le socle saute donc les étapes 9, 10 et 16.

Vous tenez `NOTES.md` comme au TP 01 : une **prédiction avant d'exécuter**, puis ce que vous avez
observé. Committez à la fin du socle, puis à la fin de l'approfondissement.

### Socle

**Fermer les classes du TP 01**

1. Passez les champs d'`AdressePostale` et de `Titulaire` en `private final`. Donnez à chaque
   classe un constructeur qui reçoit toutes les valeurs, et un accesseur `getXxx()` par champ.
   Aucun setter.
2. Le constructeur de `Titulaire` refuse un nom `null` ou vide : `isBlank()` le dit, et
   `throw new IllegalArgumentException("nom obligatoire")` arrête la construction.
3. Compilez `Main`. Recopiez dans `NOTES.md` **deux** des messages d'erreur obtenus, de deux
   formes différentes, puis réécrivez `Main` avec les constructeurs et les accesseurs jusqu'à ce
   qu'il compile et affiche les mêmes lignes qu'au TP 01. Supprimez les étapes 11 à 13 du TP 01 : elles
   modifiaient un titulaire déjà créé.

**Le constructeur qui disparaît**

4. Dans `org.sebsy.banque.modele`, écrivez la classe `Compte` avec trois champs : `numero`
   (`String`), `titulaire` (`Titulaire`) et `solde` (`double`). Pas encore de constructeur.
5. Dans `org.sebsy.banque.app`, écrivez `TestCompte`, dont le `main` fait seulement
   `Compte c = new Compte();`. Compilez-le : il passe.
6. Ajoutez à `Compte` le constructeur `Compte(String numero, Titulaire titulaire)`.
   **Prédiction** : `TestCompte` compile-t-il encore ? Compilez, recopiez le message complet.
7. Ajoutez un second constructeur, `Compte(String numero, Titulaire titulaire, double soldeInitial)`,
   et réécrivez le premier pour qu'il **délègue** au second par `this(numero, titulaire, 0.0)`.
   **Prédiction** : le message de `TestCompte` sera-t-il le même qu'à l'étape 6 ? Compilez,
   recopiez, et dites ce qui a changé.
8. Supprimez `TestCompte`.

**Un compte qui dit non**

11. Le constructeur à trois paramètres est le seul à valider. Il refuse, par une
    `IllegalArgumentException` dont le message dit pourquoi : un numéro `null` ou vide, un
    titulaire `null`, un solde initial négatif.
12. Passez les trois champs en `private`, et `numero` et `titulaire` en `final`. Écrivez
    `getNumero()`, `getTitulaire()` et `getSolde()`. **Pas de `setSolde`.**
13. Écrivez `deposer(double montant)`, qui refuse un montant inférieur ou égal à zéro.
14. Écrivez une première version de `retirer(double montant)` qui refuse **seulement** un montant
    supérieur au solde. Dans une classe `org.sebsy.banque.app.Refus`, créez un compte à `100.0`,
    appelez `retirer(-20)` et affichez son solde. **Prédiction** : quel solde ? Exécutez, recopiez,
    puis corrigez `retirer` pour qu'il refuse aussi un montant inférieur ou égal à zéro.
15. Faites lire à `Refus` un argument de la ligne de commande (`args[0]`), et déclenchez selon sa
    valeur un des quatre refus : `decouvert` (retrait supérieur au solde), `negatif` (retrait de
    −20), `depot` (dépôt de 0), `solde` (compte créé avec un solde initial de −5). Lancez :

    ```
    java -cp out org.sebsy.banque.app.Refus negatif
    java -cp out org.sebsy.banque.app.Refus solde
    ```

    Recopiez les deux traces complètes. Dans chacune, désignez la ligne `at` qui pointe vers
    **votre** test de refus, et expliquez ce que signifie `<init>` dans la seconde.

<details>
<summary>Indice : lire args sans planter quand il est vide</summary>

`args.length` vaut `0` si vous lancez la classe sans argument. Un `switch` sur
`args.length > 0 ? args[0] : ""` traite les quatre cas et un cas par défaut qui rappelle l'usage.
</details>

**Afficher un compte**

17. Redéfinissez `toString` pour qu'il rende `FR-001 : 150.0 EUR` (numéro, solde, `EUR`). Annotez-le
    `@Override`. Le TP 03 s'en sert.

### Approfondissement

**Avant `this(…)`**

9. **Prédiction.** Dans le constructeur à deux paramètres, ajoutez la ligne
   `IO.println("ouverture de " + numero);` **avant** `this(…)`. Compile-t-il ? Écrivez votre réponse,
   compilez, recopiez ce que dit `javac`.
10. Remplacez cette ligne par `IO.println("solde avant : " + solde);`, toujours avant `this(…)`.
    Même démarche : prédiction, compilation, message recopié. Expliquez en une phrase la
    différence entre les deux lignes, puis retirez-la.

**Compter et afficher**

16. Mettez votre `toString` en commentaire, le temps d'un essai, et affichez un compte avec
    `IO.println(c)`. Recopiez la ligne obtenue, dites de quoi elle est faite, puis rétablissez
    `toString`.
18. Ajoutez un compteur `private static int nbComptes` des comptes créés, incrémenté par le
    constructeur qui valide, et une méthode `static int getNbComptes()`. Placez l'incrémentation
    de sorte qu'un compte refusé ne soit **pas** compté, et justifiez la place choisie en un
    commentaire dans le code.
19. Réécrivez `Main` : trois comptes, au moins un dépôt et un retrait chacun, l'affichage des
    trois, puis la ligne `3 comptes créés`.

**Ce que reçoit une méthode**

20. Écrivez `org.sebsy.banque.app.PassageParValeur` avec trois méthodes `static` qui reçoivent un
    `Compte x` :
    - `crediter` dépose 50 sur `x` ;
    - `remplacer` affecte à `x` un **nouveau** compte, `FR-999`, et y dépose 1 000 ;
    - `vider` affecte `null` à `x`.
21. Dans `main`, créez un compte `FR-001` à `100.0`, appelez les trois méthodes l'une après
    l'autre, et affichez le compte après chaque appel, puis `getNbComptes()`.
22. **Prédiction.** Écrivez dans `NOTES.md` les quatre lignes que le programme va afficher.
    Exécutez, recopiez la sortie dans `NOTES.md`, et expliquez chaque écart.
23. Recopiez aussi la sortie **dans un commentaire** en tête de la classe, avec deux phrases :
    ce que `crediter` peut changer chez l'appelant, et ce que `remplacer` et `vider` ne peuvent
    pas changer.

<details>
<summary>Indice : la dernière ligne</summary>

Comptez les `new Compte(…)` exécutés, pas les comptes que `main` peut encore atteindre.
</details>

## Livrables

- Le projet `banque`, commité à la fin du socle et à la fin de l'approfondissement :
  `AdressePostale`, `Titulaire` et `Compte` fermés (`private`, constructeurs, aucun setter),
  `Main` et `Refus` ; `PassageParValeur` en approfondissement.
- `NOTES.md`, socle : les deux messages de l'étape 3, les prédictions et les messages des
  étapes 6 et 7, la prédiction et la sortie de l'étape 14, les deux traces de l'étape 15 et vos
  réponses.
- `NOTES.md`, approfondissement : les prédictions et les messages des étapes 9 et 10, la ligne de
  l'étape 16, la prédiction, la sortie et les explications de l'étape 22.
- Critère de « terminé » du socle :
  - aucune méthode de `Compte` ne permet d'écrire le solde sans contrôle, et aucun code hors de
    `Compte` ne peut lire ou écrire ses champs directement ;
  - `Refus negatif`, `Refus depot`, `Refus decouvert` et `Refus solde` s'arrêtent chacun sur une
    `IllegalArgumentException` dont le message nomme le refus.
- Critère de « terminé » de l'approfondissement :
  - `Main` affiche `3 comptes créés` ;
  - `PassageParValeur` porte en commentaire sa propre sortie, recopiée d'une exécution.

## Pour aller plus loin (optionnel)

- Ajoutez une constante de classe `public static final double PLAFOND = 10_000.0` et faites
  refuser par `deposer` tout dépôt qui la dépasse. Pourquoi `static` et `final` ensemble ?
- Écrivez `void Compte(String numero)` dans `Compte`, avec `void`. Que dit `javac` ? Appelez
  `new Compte("FR-005")` : que dit-il maintenant, et pourquoi ?
