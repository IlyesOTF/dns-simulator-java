# Simulateur DNS en Java

**Projet du cours de Complément de programmation, M1 IRS (Informatique, Réseaux et Systèmes), Université Paris-Saclay.**

Simulateur de résolution DNS en ligne de commande, écrit en Java 17.

> **À noter :** ce projet **simule** le fonctionnement d'un serveur DNS. Il ne parle pas le protocole DNS sur le réseau (pas d'UDP/53, pas de format de paquet DNS). La « base de données » est une table nom ↔ adresse IP lue depuis un fichier texte, que l'on interroge via un petit interpréteur de commandes.

## Fonctionnalités

| Commande | Effet |
|---|---|
| `nom.qualifie.machine` | Affiche l'adresse IP de la machine (résolution directe) |
| `adr.es.se.ip` | Affiche le nom qualifié associé à l'adresse (résolution inverse) |
| `ls [-a] domaine` | Liste les machines d'un domaine, triées par nom, ou par adresse IP avec `-a` |
| `add adr.es.se.ip nom.qualifie.machine` | Ajoute une entrée et met à jour le fichier ; erreur si l'IP ou le nom existe déjà |
| `quit` / `exit` | Quitte l'application |

Exemple de session :

```text
> www.exemple.fr
10.0.0.1
> 10.0.0.1
www.exemple.fr
> add 10.0.0.2 mail.exemple.fr
> ls -a exemple.fr
10.0.0.1 www.exemple.fr
10.0.0.2 mail.exemple.fr
> add 10.0.0.3 www.exemple.fr
ERREUR : Le nom de machine existe deja
```

## Conception

- **Modèle** : `AdresseIP`, `NomMachine` (validation des formats) et `DnsItem` (une entrée de la table).
- **`Dns`** : charge la table au démarrage, recherche par IP, par nom ou par domaine, et persiste les ajouts dans le fichier.
- **Patron Commande** : chaque action (`RechercheIpCommande`, `RechercheNomCommande`, `ListeDomaineCommande`, `AjouterItemCommande`, `QuitterCommande`) implémente l'interface `Commande` et sa méthode `execute`.
- **`DnsTUI`** : analyse la saisie de l'utilisateur et renvoie la `Commande` correspondante ; affiche les résultats.
- **`DnsApp`** : boucle principale (lire la commande → l'exécuter → afficher le résultat).
- Le chemin du fichier de données est configuré dans `src/main/resources/config.properties` (`dns.file=dns.txt`). Le fichier contient une entrée par ligne : `nom.qualifie.machine adr.es.se.ip`.

## Stack

- Java 17
- Maven (via Maven Wrapper, aucune installation requise)
- JUnit 5 pour les tests unitaires
- Checkstyle avec les règles de codage Google, exécuté automatiquement à la phase `validate`

## Compiler, tester, lancer

```bash
# Compiler, vérifier le style et lancer les tests
./mvnw verify

# Lancer uniquement les tests
./mvnw test

# Lancer l'application
./mvnw compile exec:java
```

Sous Windows, remplacer `./mvnw` par `mvnw.cmd`.
