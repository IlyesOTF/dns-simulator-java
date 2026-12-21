# Simulateur DNS en Java

TP du cours de Complément de programmation, M1 IRS (Informatique, Réseaux et Systèmes) à l'Université Paris-Saclay.

Un petit programme en ligne de commande qui fait comme un DNS : on lui donne un nom de machine, il répond l'adresse IP, et inversement. Pour être clair, ce n'est pas un vrai serveur DNS : il n'écoute pas sur le réseau et ne parle pas le protocole DNS. La « base » est un fichier texte avec une ligne par machine (`nom.qualifie.machine adr.es.se.ip`), chargé au démarrage.

## Ce qu'on peut faire

On tape les commandes dans l'invite :

- un nom de machine (`www.exemple.fr`) pour avoir son adresse IP ;
- une adresse IP (`10.0.0.1`) pour avoir le nom de la machine ;
- `ls exemple.fr` pour lister les machines d'un domaine, triées par nom, ou `ls -a exemple.fr` pour les trier par adresse ;
- `add 10.0.0.2 mail.exemple.fr` pour ajouter une entrée, qui est aussi écrite dans le fichier ; si le nom ou l'adresse existe déjà, on a une erreur ;
- `quit` ou `exit` pour sortir.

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

## Comment c'est organisé

Les classes `AdresseIP` et `NomMachine` vérifient le format de ce qu'on leur passe, et `DnsItem` représente une ligne de la table. La classe `Dns` charge le fichier, fait les recherches (par IP, par nom, par domaine) et enregistre les ajouts. Le nom du fichier n'est pas écrit en dur : il est lu dans `config.properties`.

Pour les commandes, j'ai utilisé le patron Commande : une interface `Commande` avec une méthode `execute`, et une classe par action (`RechercheIpCommande`, `RechercheNomCommande`, `ListeDomaineCommande`, `AjouterItemCommande`, `QuitterCommande`). `DnsTUI` lit ce que l'utilisateur tape et renvoie la bonne commande, et `DnsApp` tourne en boucle : lire, exécuter, afficher. Ajouter une commande revient à écrire une nouvelle classe, sans toucher à la boucle.

Le projet est en Java 17 avec Maven (le wrapper est inclus, pas besoin d'installer Maven). Les tests sont en JUnit 5 et Checkstyle vérifie le style Google à chaque build.

## Lancer le projet

```bash
./mvnw verify              # compile, vérifie le style et lance les tests
./mvnw compile exec:java   # lance l'application
```

Sous Windows, c'est `mvnw.cmd` au lieu de `./mvnw`.
