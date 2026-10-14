package fr.uvsq.cprog.collex;

/**
 * Interface représentant une commande DNS selon le patron de conception Commande
 */
public interface Commande {
  /**
   * Execute l'action de la commande sur le serveur DNS fourni
   *
   * @param dns l'instance du serveur DNS
   * @return la chaine de caracteres a afficher (ou null si aucun affichage)
   */
  String execute(Dns dns);
}
