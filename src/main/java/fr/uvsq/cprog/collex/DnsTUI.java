package fr.uvsq.cprog.collex;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Gère les interactions en mode texte (Text User Interface) avec l'utilisateur
 */
public class DnsTUI {
  private final Scanner scanner;
  private final PrintStream out;

  /**
   * Construit une interface utilisateur branchée sur l'entrée et la sortie standard
   */
  public DnsTUI() {
    this(System.in, System.out);
  }

  /**
   * Construit une interface utilisateur avec des flux personnalisés (utile pour les tests)
   *
   * @param in le flux d'entrée pour lire les commandes
   * @param out le flux de sortie pour afficher les résultats
   */
  public DnsTUI(InputStream in, PrintStream out) {
    this.scanner = new Scanner(in, StandardCharsets.UTF_8);
    this.out = out;
  }

  /**
   * Lit la prochaine ligne saisie par l'utilisateur et la convertit en objet Commande
   *
   * @return une instance de Commande correspondant a l'action demandée
   */
  public Commande nextCommande() {
    out.print("> ");
    if (!scanner.hasNextLine()) {
      return new QuitterCommande();
    }
    String line = scanner.nextLine().trim();
    return parseCommande(line);
  }

  /**
   * Analyse une chaine de caractères représentant une commande et construit l'objet Commande
   *
   * @param line la ligne de texte saisie par l'utilisateur
   * @return l'objet Commande correspondant
   */
  public Commande parseCommande(String line) {
    if (line == null || line.isBlank()) {
      return dns -> null;
    }
    String[] tokens = line.trim().split("\\s+");
    String first = tokens[0];

    if (first.equalsIgnoreCase("quit") || first.equalsIgnoreCase("exit")) {
      return new QuitterCommande();
    }

    if (first.equals("ls")) {
      if (tokens.length == 2) {
        return new ListeDomaineCommande(tokens[1], false);
      } else if (tokens.length == 3 && tokens[1].equals("-a")) {
        return new ListeDomaineCommande(tokens[2], true);
      } else {
        return dns -> "ERREUR : Syntaxe invalide. Usage : ls [-a] domaine";
      }
    }

    if (first.equals("add")) {
      if (tokens.length != 3) {
        return dns -> "ERREUR : Syntaxe invalide. Usage : add adr.es.se.ip nom.qualifie.machine";
      }
      try {
        AdresseIP ip = new AdresseIP(tokens[1]);
        NomMachine nom = new NomMachine(tokens[2]);
        return new AjouterItemCommande(ip, nom);
      } catch (IllegalArgumentException e) {
        return dns -> "ERREUR : " + e.getMessage();
      }
    }

    if (tokens.length == 1) {
      if (first.matches("^\\d+\\.\\d+\\.\\d+\\.\\d+$")) {
        try {
          return new RechercheNomCommande(new AdresseIP(first));
        } catch (IllegalArgumentException e) {
          return dns -> "ERREUR : " + e.getMessage();
        }
      } else {
        try {
          return new RechercheIpCommande(new NomMachine(first));
        } catch (IllegalArgumentException e) {
          return dns -> "ERREUR : Commande ou nom de machine invalide";
        }
      }
    }

    return dns -> "ERREUR : Commande invalide";
  }

  /**
   * Affiche le résultat de l'execution d'une commande a l'écran
   *
   * @param resultat le texte a afficher (on ignore si null ou vide)
   */
  public void affiche(String resultat) {
    if (resultat != null && !resultat.isEmpty()) {
      out.println(resultat);
    }
  }
}
