package fr.uvsq.cprog.collex;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests unitaires pour AdresseIP, NomMachine et DnsItem.
 */
public class DnsModelTest {

  @Test
  public void testAdresseIpValide() {
    AdresseIP ip = new AdresseIP("193.51.31.90");
    assertEquals("193.51.31.90", ip.toString());
  }

  @Test
  public void testAdresseIpInvalide() {
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP(null));
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP("193.51.31"));
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP("193.51.31.256"));
    assertThrows(IllegalArgumentException.class, () -> new AdresseIP("193.51.abc.90"));
  }

  @Test
  public void testAdresseIpComparaison() {
    AdresseIP ip1 = new AdresseIP("193.51.25.24");
    AdresseIP ip2 = new AdresseIP("193.51.31.154");
    assertTrue(ip1.compareTo(ip2) < 0);
  }

  @Test
  public void testNomMachineValide() {
    NomMachine nom = new NomMachine("www.uvsq.fr");
    assertEquals("www.uvsq.fr", nom.getNomQualifie());
    assertEquals("www", nom.getNomMachine());
    assertEquals("uvsq.fr", nom.getNomDomaine());
  }

  @Test
  public void testNomMachineInvalide() {
    assertThrows(IllegalArgumentException.class, () -> new NomMachine(null));
    assertThrows(IllegalArgumentException.class, () -> new NomMachine("localhost"));
    assertThrows(IllegalArgumentException.class, () -> new NomMachine(".uvsq.fr"));
    assertThrows(IllegalArgumentException.class, () -> new NomMachine("www."));
  }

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
