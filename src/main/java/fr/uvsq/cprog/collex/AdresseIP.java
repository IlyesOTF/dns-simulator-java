package fr.uvsq.cprog.collex;

import java.util.Objects;

/**
 * Représente une adresse ipv4 valide (ex: 192.168.0.1)
 */
public class AdresseIP implements Comparable<AdresseIP> {
  private final String ip;
  private final int[] octets;

  /**
   * Construit une adresse IP à partir d'une chaine de caractères
   *
   * @param ip la chaine qui represente l'adresse IP
   * @throws IllegalArgumentException si le format de l'adresse IP est pas valide
   */
  public AdresseIP(String ip) {
    if (ip == null) {
      throw new IllegalArgumentException("L'adresse IP ne peut pas être nulle.");
    }
    String trimmed = ip.trim();
    String[] parts = trimmed.split("\\.", -1);
    if (parts.length != 4) {
      throw new IllegalArgumentException("Format d'adresse IP invalide : " + ip);
    }
    this.octets = new int[4];
    for (int i = 0; i < 4; i++) {
      try {
        int val = Integer.parseInt(parts[i]);
        if (val < 0 || val > 255) {
          throw new IllegalArgumentException("Octet hors limites (0-255) : " + ip);
        }
        this.octets[i] = val;
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Octet non numérique dans l'IP : " + ip, e);
      }
    }
    this.ip = trimmed;
  }

  public String getIp() {
    return ip;
  }

  @Override
  public String toString() {
    return ip;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof AdresseIP)) {
      return false;
    }
    AdresseIP adresseIp = (AdresseIP) o;
    return Objects.equals(ip, adresseIp.ip);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ip);
  }

  @Override
  public int compareTo(AdresseIP other) {
    for (int i = 0; i < 4; i++) {
      int cmp = Integer.compare(this.octets[i], other.octets[i]);
      if (cmp != 0) {
        return cmp;
      }
    }
    return 0;
  }
}
