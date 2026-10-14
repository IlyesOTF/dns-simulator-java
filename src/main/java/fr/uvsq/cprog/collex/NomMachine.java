package fr.uvsq.cprog.collex;

import java.util.Objects;

/**
 * Représente un nom qualifié de machine (ex: www.uvsq.fr)
 */
public class NomMachine implements Comparable<NomMachine> {
  private final String nomQualifie;
  private final String nomMachine;
  private final String nomDomaine;

  /**
   * Construit un nom qualifié de machine + sépare le nom de machine du domaine
   *
   * @param nomQualifie le nom complet sous la forme machine.domaine.local
   * @throws IllegalArgumentException si le nom est invalide
   */
  public NomMachine(String nomQualifie) {
    if (nomQualifie == null) {
      throw new IllegalArgumentException("Le nom qualifié ne peut pas etre null");
    }
    String trimmed = nomQualifie.trim();
    int firstDot = trimmed.indexOf('.');
    if (firstDot <= 0 || firstDot == trimmed.length() - 1) {
      throw new IllegalArgumentException("Nom qualifié invalide : " + nomQualifie);
    }
    this.nomQualifie = trimmed;
    this.nomMachine = trimmed.substring(0, firstDot);
    this.nomDomaine = trimmed.substring(firstDot + 1);
  }

  /**
   * Retourne le nom qualifié complet (machine + domaine)
   *
   * @return le nom qualifié complet
   */
  public String getNomQualifie() {
    return nomQualifie;
  }

  /**
   * Retourne uniquement le nom de la machine (partie 1 avant le premier point)
   *
   * @return le nom de la machine
   */
  public String getNomMachine() {
    return nomMachine;
  }

  /**
   * Retourne uniquement le nom de domaine (partie 2 après le premier point)
   *
   * @return le nom de domaine
   */
  public String getNomDomaine() {
    return nomDomaine;
  }

  /**
   * Retourne la représentation textuelle du nom qualifié
   *
   * @return le nom qualifié sous forme de String
   */
  @Override
  public String toString() {
    return nomQualifie;
  }

  /**
   * Vérifie l'égalité entre ce nom de machine et un autre objet
   *
   * @param o l'objet a comparer
   * @return true si les deux noms qualifiés sont identiques, false sinon
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof NomMachine)) {
      return false;
    }
    NomMachine that = (NomMachine) o;
    return Objects.equals(nomQualifie, that.nomQualifie);
  }

  /**
   * Calcule le code de hachage du nom qualifié pour l'utilisation dans les collections
   *
   * @return le hash code du nom qualifié
   */
  @Override
  public int hashCode() {
    return Objects.hash(nomQualifie);
  }

  /**
   * Compare ce nom qualifié a un autre par ordre lexicographique
   *
   * @param other l'autre nom de machine a comparer
   * @return un entier négatif, zéro ou positif selon l'ordre alphabétique
   */
  @Override
  public int compareTo(NomMachine other) {
    return this.nomQualifie.compareTo(other.nomQualifie);
  }
}
