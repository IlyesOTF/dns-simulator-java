package fr.uvsq.cprog.collex;

import java.util.Objects;

/**
 * Représente une entrée du DNS qui associe une adresse IP + un nom de machine
 */
public class DnsItem {
  private final AdresseIP adresseIp;
  private final NomMachine nomMachine;

  /**
   * Construit une entrée DNS à partir d'une adresse IP et d'un nom de machine
   *
   * @param adresseIp l'adresse IP
   * @param nomMachine le nom qualifié de la machine
   * @throws IllegalArgumentException si l'un des paramètre est null
   */
  public DnsItem(AdresseIP adresseIp, NomMachine nomMachine) {
    if (adresseIp == null || nomMachine == null) {
      throw new IllegalArgumentException("L'adresse IP et le nom ne peuvent pas être nulles");
    }
    this.adresseIp = adresseIp;
    this.nomMachine = nomMachine;
  }

  /**
   * Retourne l'adresse IP associée a cette entrée DNS
   *
   * @return l'objet AdresseIP
   */
  public AdresseIP getAdresseIp() {
    return adresseIp;
  }

  /**
   * Retourne le nom de machine associé a cette entrée DNS
   *
   * @return l'objet NomMachine
   */
  public NomMachine getNomMachine() {
    return nomMachine;
  }

  /**
   * Retourne la chaîne formatée "adresse.ip nom.qualifie" pour l'affichage
   *
   * @return la représentation textuelle de l'entrée DNS
   */
  @Override
  public String toString() {
    return adresseIp.toString() + " " + nomMachine.toString();
  }

  /**
   * Vérifie l'égalité entre cette entrée DNS et un autre objet
   *
   * @param o l'objet à comparer
   * @return true si l'IP et le nom machine sont identiques, false sinon
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof DnsItem)) {
      return false;
    }
    DnsItem dnsItem = (DnsItem) o;
    return Objects.equals(adresseIp, dnsItem.adresseIp)
        && Objects.equals(nomMachine, dnsItem.nomMachine);
  }

  /**
   * Calcule le code de hashage de l'entrée DNS
   *
   * @return le hash code combiné de l'IP et du nom de machine
   */
  @Override
  public int hashCode() {
    return Objects.hash(adresseIp, nomMachine);
  }
}
