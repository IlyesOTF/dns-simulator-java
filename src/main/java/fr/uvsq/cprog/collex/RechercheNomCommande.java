package fr.uvsq.cprog.collex;

/**
 * Commande permettant de rechercher le nom qualifié de machine associé à une adresse IP.
 */
public class RechercheNomCommande implements Commande {
  private final AdresseIP adresseIp;

  /**
   * Construit une commande de recherche de nom de machine.
   *
   * @param adresseIp l'adresse IP à rechercher
   */
  public RechercheNomCommande(AdresseIP adresseIp) {
    this.adresseIp = adresseIp;
  }

  /**
   * Retourne l'adresse IP recherchée par cette commande.
   *
   * @return l'objet AdresseIP
   */
  public AdresseIP getAdresseIp() {
    return adresseIp;
  }

  /**
   * Exécute la recherche du nom qualifié dans le DNS.
   *
   * @param dns l'instance du serveur DNS
   * @return le nom qualifié trouvé ou un message d'erreur si l'adresse IP n'existe pas
   */
  @Override
  public String execute(Dns dns) {
    DnsItem item = dns.getItem(adresseIp);
    if (item == null) {
      return "ERREUR : Adresse IP introuvable !";
    }
    return item.getNomMachine().toString();
  }
}
