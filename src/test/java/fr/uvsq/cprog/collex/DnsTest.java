package fr.uvsq.cprog.collex;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests unitaires pour la classe DNS.
 */
public class DnsTest {

  @TempDir
  Path tempDir;

  private Path dbFile;
  private Dns dns;

  /**
   * Initialise une base de données temporaire avant chaque test
   *
   * @throws IOException en cas d'erreur de création du fichier temporaire
   */
  @BeforeEach
  public void setUp() throws IOException {
    dbFile = tempDir.resolve("test_dns.txt");
    List<String> initialLines = List.of(
        "ecampus.uvsq.fr 193.51.25.12",
        "poste.uvsq.fr 193.51.31.154",
        "www.uvsq.fr 193.51.31.90"
    );
    Files.write(dbFile, initialLines, StandardCharsets.UTF_8);
    dns = new Dns(dbFile);
  }

  /**
   * Vérifie la recherche d'une entrée DNS a partir d'une adresse IP existante/inexistante
   */
  @Test
  public void testGetItemByIp() {
    DnsItem item = dns.getItem(new AdresseIP("193.51.31.90"));
    assertNotNull(item);
    assertEquals("www.uvsq.fr", item.getNomMachine().toString());
    assertNull(dns.getItem(new AdresseIP("10.0.0.1")));
  }

  /**
   * Vérifie la recherche d'une entrée DNS a partir d'un nom de machine existant et inexistant
   */
  @Test
  public void testGetItemByNom() {
    DnsItem item = dns.getItem(new NomMachine("ecampus.uvsq.fr"));
    assertNotNull(item);
    assertEquals("193.51.25.12", item.getAdresseIp().toString());
    assertNull(dns.getItem(new NomMachine("inconnu.uvsq.fr")));
  }

  /**
   * Vérifie la récupération et le tri par nom des machines appartenant a un domaine donné
   */
  @Test
  public void testGetItemsDomaine() {
    List<DnsItem> items = dns.getItems("uvsq.fr");
    assertEquals(3, items.size());
    assertEquals("ecampus.uvsq.fr", items.get(0).getNomMachine().toString());
    assertEquals("poste.uvsq.fr", items.get(1).getNomMachine().toString());
    assertEquals("www.uvsq.fr", items.get(2).getNomMachine().toString());
  }

  /**
   * Vérifie l'ajout d'une nouvelle machine en mémoire et sa sauvegarde dans le fichier
   *
   * @throws IOException en cas d'erreur de lecture/écriture du fichier
   */
  @Test
  public void testAddItemSuccessAndPersistence() throws IOException {
    dns.addItem(new AdresseIP("193.51.25.24"), new NomMachine("pikachu.uvsq.fr"));
    DnsItem added = dns.getItem(new NomMachine("pikachu.uvsq.fr"));
    assertNotNull(added);
    assertEquals("193.51.25.24", added.getAdresseIp().toString());

    List<String> lines = Files.readAllLines(dbFile, StandardCharsets.UTF_8);
    assertEquals(4, lines.size());
    assertTrue(lines.contains("pikachu.uvsq.fr 193.51.25.24"));
  }

  /**
   * Vérifie qu'une exception est levée pendant l'ajout d'un nom de machine deja existant
   */
  @Test
  public void testAddItemDuplicateNomThrowsException() {
    IllegalArgumentException ex = assertThrows(
        IllegalArgumentException.class,
        () -> dns.addItem(new AdresseIP("193.51.25.90"), new NomMachine("www.uvsq.fr"))
    );
    assertEquals("ERREUR : Le nom de machine existe deja", ex.getMessage());
  }

  /**
   * Vérifie qu'une exception est levée pednant l'ajout d'une adresse IP deja existante
   */
  @Test
  public void testAddItemDuplicateIpThrowsException() {
    IllegalArgumentException ex = assertThrows(
        IllegalArgumentException.class,
        () -> dns.addItem(new AdresseIP("193.51.31.90"), new NomMachine("nouveau.uvsq.fr"))
    );
    assertEquals("ERREUR : L'adresse IP existe deja", ex.getMessage());
  }

  /**
   * Vérifie que le constructeur par défaut charge correctement le fichier via config.properties
   *
   * @throws IOException en cas d'erreur de chargement
   */
  @Test
  public void testDefaultConstructorWithProperties() throws IOException {
    Dns defaultDns = new Dns();
    assertNotNull(defaultDns.getItem(new NomMachine("www.uvsq.fr")));
  }
}
