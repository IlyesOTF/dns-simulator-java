package fr.uvsq.cprog.collex;

import java.io.IOException;

/**
 * Classe principale de l'application DNS
 */
public class DnsApp {
  private Dns dns;
  private DnsTUI tui;

  /**
   * Constructeur par defaut qui initialise le DNS et l'interface texte
   *
   * @throws IOException si le fichier de bdd peut pas etre lu
   */
  public DnsApp() throws IOException {
    this.dns = new Dns();
    this.tui = new DnsTUI();
  }

  /**
   * Constructeur permettant de passer un DNS et une interface (pour les tests)
   *
   * @param dns le serveur DNS
   * @param tui l'interface utilisateur
   */
  public DnsApp(Dns dns, DnsTUI tui) {
    this.dns = dns;
    this.tui = tui;
  }

  /**
   * Lance la boucle principale d'interaction avec l'utilisateur
   */
  public void run() {
    boolean continuer = true;
    while (continuer) {
      Commande cmd = tui.nextCommande();
      if (cmd instanceof QuitterCommande) {
        continuer = false;
      } else {
        String res = cmd.execute(dns);
        tui.affiche(res);
      }
    }
  }

  /**
   * Méthode principale pour démarrer le programme
   *
   * @param args arguments de la ligne de commande
   */
  public static void main(String[] args) {
    try {
      DnsApp app = new DnsApp();
      app.run();
    } catch (IOException e) {
      System.out.println("Erreur au lancement : " + e.getMessage());
    }
  }
}
