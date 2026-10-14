package fr.uvsq.cprog.collex;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests unitaires pour les classes AdresseIP, NomMachine et DnsItem
 */
public class DnsModelTest {

  /**
   * Vérifie la création et le formatage d'une adresse IP valide
   */
  @Test
  public void testAdresseIpValide() {
    AdresseIP ip = new AdresseIP("193.51.31.90");
    assertEquals("193.51.31.90", ip.toString());
  }

  /**
   * Vérifie qu'une exception est levée pour des formats d'adresse IP invalides
   */
  @Test
  public void testAdresseIpInvalide() {
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP(null));
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP("193.51.31"));
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP("193.51.31.256"));
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP("193.51.abc.90"));
  }

  /**
   * Vérifie que la comparaison entre 2 adresses IP s'effectue numériquement octet par octet
   */
  @Test
  public void testAdresseIpComparaison() {
    AdresseIP ip1 = new AdresseIP("193.51.25.24");
    AdresseIP ip2 = new AdresseIP("193.51.31.154");
    assertTrue(ip1.compareTo(ip2) < 0);
  }

  /**
   * Vérifie l'extraction du nom de machine et du nom de domaine pour un nom qualifié valide
   */
  @Test
  public void testNomMachineValide() {
    NomMachine nom = new NomMachine("www.uvsq.fr");
    assertEquals("www.uvsq.fr", nom.getNomQualifie());
    assertEquals("www", nom.getNomMachine());
    assertEquals("uvsq.fr", nom.getNomDomaine());
  }

  /**
   * Vérifie qu'une exception est levée pour les noms qualifiés mal formés
   */
  @Test
  public void testNomMachineInvalide() {
    assertThrows(IllegalArgumentException.class, () -> new NomMachine(null));
    assertThrows(IllegalArgumentException.class, () -> new NomMachine("localhost"));
    assertThrows(IllegalArgumentException.class, () -> new NomMachine(".uvsq.fr"));
    assertThrows(IllegalArgumentException.class, () -> new NomMachine("www."));
  }

  /**
   * Vérifie le bon fonctionnement des accesseurs et de l'affichage d'un DnsItem
   */
  @Test
  public void testDnsItem() {
    AdresseIP ip = new AdresseIP("193.51.31.90");
    NomMachine nom = new NomMachine("www.uvsq.fr");
    DnsItem item = new DnsItem(ip, nom);
    assertEquals(ip, item.getAdresseIp());
    assertEquals(nom, item.getNomMachine());
    assertEquals("193.51.31.90 www.uvsq.fr", item.toString());
  }
}
