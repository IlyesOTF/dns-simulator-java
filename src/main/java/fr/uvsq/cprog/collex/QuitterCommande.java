package fr.uvsq.cprog.collex;

/**
 * Commande permettant de quitter l'application DNS
 */
public class QuitterCommande implements Commande {

  /**
   * Execute la commande de fermeture de l'application
   *
   * @param dns l'instance du serveur DNS
   * @return null car aucun affichage spécifique n'est attendu
   */
  @Override
  public String execute(Dns dns) {
    return null;
  }
}
