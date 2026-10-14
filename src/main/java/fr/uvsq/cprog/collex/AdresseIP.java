package fr.uvsq.cprog.collex;

import java.util.Objects;

/**
 * Représente une adresse ipv4 valide (ex: 192.168.0.1)
 */
public class AdresseIP implements Comparable<AdresseIP> {
  private final String ip;
  private final int[] octets;

  /**
   * Construit une adresse IP depuis une chaine de caractère et vérifie sa validitée
   *
   * @param ip la chaîne qui represente l'adresse IP
   * @throws IllegalArgumentException si le format de l'adresse IP est invalide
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

  /**
   * Retourne la chaine de caracteres représentant l'adresse IP
   *
   * @return l'adresse IP sous forme de String
   */
  public String getIp() {
    return ip;
  }

  /**
   * Retourne la représentation texte de l'adresse IP
   *
   * @return la chaîne de l'adresse IP
   */
  @Override
  public String toString() {
    return ip;
  }

  /**
   * Vérifie l'égalité entre cette adresse IP et un autre objet
   *
   * @param o l'objet à comparer
   * @return true si les 2 objets représentent la même adresse IP, false sinon
   */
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

  /**
   * Calcule le code de hashage de l'adresse IP pour les collections
   *
   * @return le hash code de l'adresse IP
   */
  @Override
  public int hashCode() {
    return Objects.hash(ip);
  }

  /**
   * Compare cette adresse IP avec une autre octet par octet (ordre numérique)
   *
   * @param other l'autre adresse IP à comparer
   * @return un entier négatif, zéro ou positif selon l'ordre numérique des octets
   */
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
