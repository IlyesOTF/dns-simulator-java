package fr.uvsq.cprog.collex;

import java.util.Objects;

/**
 * Représente une entrée du DNS qui associe une adresse IP + un nom de machine
 */
public class DnsItem {
  private final AdresseIP adresseIp;
  private final NomMachine nomMachine;

  /**
   * Construit une entrée DNS
   *
   * @param adresseIp l'adresse IP
   * @param nomMachine le nom qualifié de la machine
   */
  public DnsItem(AdresseIP adresseIp, NomMachine nomMachine) {
    if (adresseIp == null || nomMachine == null) {
      throw new IllegalArgumentException("L'adresse IP et le nom ne peuvent pas être nuls.");
    }
    this.adresseIp = adresseIp;
    this.nomMachine = nomMachine;
  }

  public AdresseIP getAdresseIp() {
    return adresseIp;
  }

  public NomMachine getNomMachine() {
    return nomMachine;
  }

  @Override
  public String toString() {
    return adresseIp.toString() + " " + nomMachine.toString();
  }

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

  @Override
  public int hashCode() {
    return Objects.hash(adresseIp, nomMachine);
  }
}
