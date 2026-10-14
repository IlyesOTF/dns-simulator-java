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
   * Construit un nom qualifié de machine
   *
   * @param nomQualifie le nom complet sous la forme machine.domaine.local
   * @throws IllegalArgumentException si le nom est pas valide
   */
  public NomMachine(String nomQualifie) {
    if (nomQualifie == null) {
      throw new IllegalArgumentException("Le nom qualifié ne peut pas être nul.");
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

  public String getNomQualifie() {
    return nomQualifie;
  }

  public String getNomMachine() {
    return nomMachine;
  }

  public String getNomDomaine() {
    return nomDomaine;
  }

  @Override
  public String toString() {
    return nomQualifie;
  }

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

  @Override
  public int hashCode() {
    return Objects.hash(nomQualifie);
  }

  @Override
  public int compareTo(NomMachine other) {
    return this.nomQualifie.compareTo(other.nomQualifie);
  }
}
