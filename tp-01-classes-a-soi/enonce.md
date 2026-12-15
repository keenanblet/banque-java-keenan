# TP 01 — Des classes à soi

> Module *Java · Programmation objet* · Séance 1 · Durée estimée : **1h30** · Niveau : débutant

## Objectifs d'apprentissage

À l'issue de ce TP, vous êtes capable de :

- écrire une classe dans un package et l'utiliser depuis un autre package ;
- créer plusieurs objets avec `new` et dire combien d'objets existent à un moment donné ;
- prédire ce que devient un objet quand deux variables y font référence ;
- en approfondissement : lire un message `NullPointerException` jusqu'au bout et nommer la
  référence qui manquait.

## Contexte

La banque du fil rouge commence par ses clients : une adresse et un titulaire, deux types que vous
écrivez vous-même au lieu de sept variables. Le `Compte` du TP 02 reprendra ces deux classes.

## Prérequis

- JDK 25 (25.0.5 ou plus récent, `java -version`) et IntelliJ IDEA, comme au module
  *Les fondamentaux*.
- Un terminal : PowerShell sous Windows, le terminal sous Linux et macOS.
- Git (`git --version` doit répondre). Une fois le projet créé (étape 1), initialisez son dépôt à
  la racine de `banque` comme au TP 01 de *Java · Les fondamentaux* : un `.gitignore` avec `out/`,
  `*.class` et `.idea/`, puis `git init -b main`.
- Le cours de la partie 1 : classe, instance, référence, `null`, packages.

Ce TP ne demande aucun constructeur ni aucune méthode dans vos classes : c'est le sujet de la
partie 2.

## Instructions

Faites le socle d'abord. L'approfondissement est pour qui a fini ; une étape garde son numéro
d'une section à l'autre.

Vous tenez un fichier `NOTES.md` à la racine du projet. Plusieurs étapes vous demandent d'y écrire
une **prédiction avant d'exécuter**, puis ce que vous avez observé. Une prédiction fausse n'est pas
un problème ; une prédiction absente, si. Committez à la fin du socle, puis à la fin de
l'approfondissement.

### Socle

**Le projet**

1. Créez dans IntelliJ un projet Java nommé `banque`, sans Maven ni Gradle, avec le JDK 25. Ses
   sources vont dans `src/`.
2. Créez deux packages : `org.sebsy.banque.modele` pour les classes du domaine, et
   `org.sebsy.banque.app` pour les programmes qui s'en servent. Les TP suivants les reprennent.

**Deux types à soi**

3. Dans `org.sebsy.banque.modele`, écrivez la classe `AdressePostale`, avec quatre champs :
   `numero` (un `int`), `rue`, `codePostal` et `ville` (trois `String`). Ne mettez **aucun
   modificateur** devant les champs.
4. Dans le même package, écrivez la classe `Titulaire`, avec trois champs, sans modificateur
   non plus : `nom`, `prenom`, et `adresse`, de type `AdressePostale`.
5. Dans `org.sebsy.banque.app`, écrivez une classe `Main` dont le `main` crée une adresse et lui
   donne un numéro : `siege.numero = 12;`.
6. **Prédiction.** Écrivez dans `NOTES.md` si ce `main` compile, et pourquoi. Puis compilez-le
   **en ligne de commande**, depuis la racine du projet :

   ```
   javac -d out -sourcepath src src/org/sebsy/banque/app/Main.java
   ```

   Recopiez le message obtenu, mot pour mot, avec son numéro de ligne.
7. Ajoutez `public` devant chaque champ des deux classes, et recompilez jusqu'à ce que `javac` ne
   dise plus rien. Le TP 02 refermera ces champs.

<details>
<summary>Indice : pourquoi le même code passerait-il dans le package modele ?</summary>

Un champ sans modificateur est visible dans son propre package, et seulement là. `Main` vit dans
`org.sebsy.banque.app` : pour elle, ces champs n'existent pas.
</details>

**Des objets**

8. Dans `Main`, créez **deux** adresses différentes et **trois** titulaires. Deux des titulaires
   habitent ensemble : donnez-leur le **même objet** `AdressePostale`, pas deux adresses identiques.
9. Écrivez dans `Main` une méthode `static void afficher(Titulaire t)` qui affiche une ligne de la
   forme `Awa Diallo, 12 rue Racine 44000 Nantes`. Appelez-la sur les trois titulaires.
10. Lancez le programme :

    ```
    java -cp out org.sebsy.banque.app.Main
    ```

    Recopiez la sortie dans `NOTES.md`, puis répondez : combien d'objets `AdressePostale` votre
    programme a-t-il créés ? Combien d'objets `Titulaire` ?

**Deux références, un objet**

Ajoutez chaque bloc ci-dessous à la fin de `main`, avec une prédiction écrite avant chaque
exécution.

11. Déclarez `Titulaire alias = t1;` (`t1` est l'un de vos titulaires), puis modifiez
    `alias.prenom`. Affichez `t1.prenom`. Prédisez, exécutez, recopiez.
12. L'un des deux titulaires qui habitent ensemble déménage dans la même ville : modifiez la rue
    de **son** adresse, en passant par lui (`t2.adresse.rue = …`). Affichez l'adresse de l'**autre**
    titulaire du foyer. Prédisez, exécutez, recopiez, et expliquez en une phrase ce que vous voyez.
13. Créez un quatrième titulaire avec exactement les mêmes nom, prénom et adresse que `t1`.
    Affichez `t1 == alias`, puis `t1 == quatrieme`. Prédisez les deux valeurs, exécutez, recopiez.

<details>
<summary>Indice : ce que contient une variable de type classe</summary>

`new` crée un objet et rend son adresse en mémoire. La variable garde cette adresse, pas l'objet.
Copier la variable copie l'adresse : deux noms pour le même objet. Et `==` compare les adresses,
jamais le contenu.
</details>

### Approfondissement

**Une référence vers rien**

14. Créez un cinquième titulaire avec un nom et un prénom, **sans** lui donner d'adresse. Appelez
    `afficher` sur lui.
15. **Prédiction.** Écrivez dans `NOTES.md` ce qui va se passer, et à quelle ligne de votre code.
16. Compilez et lancez **en ligne de commande**, comme à l'étape 6. Recopiez le message d'erreur
    complet, les lignes `at` comprises.
17. Lancez maintenant le même `main` depuis IntelliJ (le triangle vert à côté de `main`).
    Recopiez la première ligne du message. Comparez-la à celle de l'étape 16 : quel mot a changé ?
    Écrivez en une phrase ce qu'IntelliJ fait de plus que votre commande `javac`.
18. Dans le message, quelle référence valait `null` ? Désignez la ligne de votre code qui l'a
    déréférencée, puis corrigez le programme pour qu'il n'y ait plus d'exception, sans supprimer le
    cinquième titulaire.

<details>
<summary>Indice : l'option qui fait la différence</summary>

Par défaut, `javac` ne garde pas les noms des variables locales et des paramètres dans le `.class`.
L'option `-g` les y met, et la JVM peut alors les citer. Essayez `javac -g -d out -sourcepath src …`
et relancez.
</details>

## Livrables

- Le projet `banque`, commité à la fin du socle et à la fin de l'approfondissement, avec les
  packages `org.sebsy.banque.modele` (`AdressePostale`, `Titulaire`) et `org.sebsy.banque.app`
  (`Main`).
- `NOTES.md`, socle : le message de l'étape 6, la sortie de l'étape 10 et le décompte des objets,
  les prédictions et les sorties des étapes 11 à 13.
- `NOTES.md`, approfondissement : la prédiction de l'étape 15, les deux messages d'erreur des
  étapes 16 et 17, et vos réponses aux questions 17 et 18.
- Critère de « terminé » du socle :
  - `java -cp out org.sebsy.banque.app.Main` s'exécute jusqu'au bout, sans exception ;
  - deux de vos titulaires partagent un seul objet `AdressePostale`, et la sortie de l'étape 12 le
    montre.
- Critère de « terminé » de l'approfondissement : le cinquième titulaire, sans adresse, s'affiche
  sans exception.

## Pour aller plus loin (optionnel)

- Ajoutez un champ `pays` à `AdressePostale`. Comptez les lignes de `Main` que vous devez
  modifier. Combien en auriez-vous modifié avec quatre variables séparées par adresse ?
- Rangez vos trois titulaires dans un tableau `Titulaire[]` et affichez-les dans une boucle.
  Que vaut chaque case d'un `new Titulaire[3]` avant que vous la remplissiez ?
