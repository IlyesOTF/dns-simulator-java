package fr.uvsq.cprog.collex;

import java.io.IOException;

/**
 * Commande permettant d'ajouter un couple (adresse IP + nom machine) dans le DNS
 */
public class AjouterItemCommande implements Commande {
  private final AdresseIP adresseIp;
  private final NomMachine nomMachine;

  /**
   * Construit une commande d'ajout d'entrée DNS
   *
   * @param adresseIp l'adresse IP de la machine a ajouter
   * @param nomMachine le nom qualifié de la machine a ajouter
   */
  public AjouterItemCommande(AdresseIP adresseIp, NomMachine nomMachine) {
    this.adresseIp = adresseIp;
    this.nomMachine = nomMachine;
  }

  /**
   * Retourne l'adresse IP associée a cette commande d'ajout
   *
   * @return l'objet AdresseIP
   */
  public AdresseIP getAdresseIp() {
    return adresseIp;
  }

  /**
   * Retourne le nom de machine associé a cette commande d'ajout
   *
   * @return l'objet NomMachine
   */
  public NomMachine getNomMachine() {
    return nomMachine;
  }

  /**
   * Execute l'ajout dans le DNS et capture les erreurs éventuelles (doublon ou erreur I/O)
   *
   * @param dns l'instance du serveur DNS
   * @return null si l'ajout a réussi, ou le message d'erreur en cas d'échec
   */
  @Override
  public String execute(Dns dns) {
    try {
      dns.addItem(adresseIp, nomMachine);
      return null;
    } catch (IllegalArgumentException | IOException e) {
      return e.getMessage();
    }
  }
}
