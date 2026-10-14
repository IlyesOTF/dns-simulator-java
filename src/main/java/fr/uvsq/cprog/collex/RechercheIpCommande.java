package fr.uvsq.cprog.collex;

/**
 * Commande permettant de rechercher l'adresse IP associée a un nom qualifié de machine
 */
public class RechercheIpCommande implements Commande {
  private final NomMachine nomMachine;

  /**
   * Construit une commande de recherche d'adresse IP
   *
   * @param nomMachine le nom qualifié de la machine a rechercher
   */
  public RechercheIpCommande(NomMachine nomMachine) {
    this.nomMachine = nomMachine;
  }

  /**
   * Retourne le nom de machine recherché par cette commande
   *
   * @return l'objet NomMachine
   */
  public NomMachine getNomMachine() {
    return nomMachine;
  }

  /**
   * Exécute la recherche d'adresse IP dans le DNS
   *
   * @param dns l'instance du serveur DNS
   * @return l'adresse IP trouvée / sinon un message d'erreur si la machine n'existe pas
   */
  @Override
  public String execute(Dns dns) {
    DnsItem item = dns.getItem(nomMachine);
    if (item == null) {
      return "ERREUR : Machine introuvable";
    }
    return item.getAdresseIp().toString();
  }
}
