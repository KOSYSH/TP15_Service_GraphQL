# TP15 – Service GraphQL avec Spring Boot

## 1. Lancement de l’application

Le projet Maven `banque-service` utilise Spring Boot, Spring for GraphQL, Spring Data JPA et une base H2 en mémoire. Dans IntelliJ, nous lançons `BanqueServiceApplication` avec Java 21, puis nous ouvrons [GraphiQL](http://localhost:8082/graphiql).

## 2. Tests des comptes avec GraphiQL

### Création d’un compte

![Création du compte avec saveCompte](Screenshot_20261207_091622.png)

La mutation `saveCompte` crée un compte de type `COURANT` avec un solde de 1 500. La réponse renvoie l’identifiant `1`.

### Liste des comptes

![Liste des comptes](Screenshot_20261207_091655.png)

La requête `allComptes` affiche le compte créé avec son identifiant, son solde, sa date de création et son type.

### Recherche par identifiant

![Recherche du compte 1](Screenshot_20261207_091717.png)

La requête `compteById(id: 1)` retrouve ce compte.

![Recherche avec une variable GraphQL](Screenshot_20261207_091810.png)

Nous avons refait la recherche avec la variable `$id` et la valeur `{"id": 1}` dans l’onglet **Variables**. Cette requête demande seulement `id` et `type`, et la réponse contient ces deux champs.

### Statistiques des soldes

![Statistiques des soldes](Screenshot_20261207_091825.png)

La requête `totalSolde` retourne un compte, une somme de 1 500 et une moyenne de 1 500.

## 3. Tests des transactions avec GraphiQL

### Erreur au premier essai

![Erreur de liaison de l’argument avant la correction](addTransaction-before-fix.png)

La mutation envoie un argument nommé `transaction`. Avec `@Argument` seul, Spring cherchait le nom du paramètre Java `transactionRequest`. Le paramètre valait donc `null` et l’appel à `getCompteId()` échouait. La réponse GraphQL contenait une erreur et le dépôt n’était pas enregistré.

### Correction et nouvel essai

Nous avons précisé le nom de l’argument dans le contrôleur pour lier `transaction` au paramètre Java `transactionRequest`.

```java
@MutationMapping
public Transaction addTransaction(@Argument("transaction") TransactionRequest transactionRequest) {
```

Après le redémarrage, H2 était vide. La première tentative a renvoyé `Compte not found`. Nous avons recréé le compte avec `saveCompte` et utilisé l’identifiant renvoyé pour relancer la mutation.

![Ajout réussi du dépôt après la correction](Screenshot_20261207_092439.png)

La même mutation enregistre un dépôt de 500 pour le compte `1`. La réponse renvoie la transaction avec l’identifiant `1`.

### Vérification du dépôt

![Transactions du compte et statistiques](Screenshot_20261207_092452.png)

La requête `compteTransactions(id: 1)` affiche le dépôt enregistré. Dans la même requête, `transactionStats` confirme une transaction, 500 de dépôts et 0 de retraits.
