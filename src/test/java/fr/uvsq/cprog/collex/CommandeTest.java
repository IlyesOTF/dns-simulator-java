package fr.uvsq.cprog.collex;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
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
 * Tests unitaires pour toutes les classes qui implémente l'interface Commande
 */
public class CommandeTest {

  @TempDir
  Path tempDir;

  private Dns dns;

  /**
   * Initialise une instance de DNS avec des données de test avant chaque test
   *
   * @throws IOException en cas d'erreur d'écriture du fichier temporaire
   */
  @BeforeEach
  public void setUp() throws IOException {
    Path dbFile = tempDir.resolve("test_dns.txt");
    List<String> initialLines = List.of(
        "ecampus.uvsq.fr 193.51.25.12",
        "poste.uvsq.fr 193.51.31.154",
        "www.uvsq.fr 193.51.31.90"
    );
    Files.write(dbFile, initialLines, StandardCharsets.UTF_8);
    dns = new Dns(dbFile);
  }

  /**
   * Vérifie que RechercheIpCommande retourne bien l'IP d'un nom connu ou une erreur sinon
   */
  @Test
  public void testRechercheIpCommande() {
    NomMachine nom = new NomMachine("www.uvsq.fr");
    RechercheIpCommande cmd = new RechercheIpCommande(nom);
    assertEquals(nom, cmd.getNomMachine());
    assertEquals("193.51.31.90", cmd.execute(dns));

    Commande cmdInconnu = new RechercheIpCommande(new NomMachine("inconnu.uvsq.fr"));
    assertTrue(cmdInconnu.execute(dns).startsWith("ERREUR"));
  }

  /**
   * Vérifie que RechercheNomCommande retourne bien le nom associé à une IP ou une erreur sinon
   */
  @Test
  public void testRechercheNomCommande() {
    AdresseIP ip = new AdresseIP("193.51.31.90");
    RechercheNomCommande cmd = new RechercheNomCommande(ip);
    assertEquals(ip, cmd.getAdresseIp());
    assertEquals("www.uvsq.fr", cmd.execute(dns));

    Commande cmdInconnue = new RechercheNomCommande(new AdresseIP("10.0.0.1"));
    assertTrue(cmdInconnue.execute(dns).startsWith("ERREUR"));
  }

  /**
   * Vérifie le listage d'un domaine trié par nom de machine et par adresse IP (-a)
   *
   * @throws IOException en cas d'erreur lors de l'ajout d'une machine
   */
  @Test
  public void testListeDomaineCommandeTriNomEtTriIp() throws IOException {
    dns.addItem(new AdresseIP("193.51.25.24"), new NomMachine("pikachu.uvsq.fr"));

    ListeDomaineCommande lsNom = new ListeDomaineCommande("uvsq.fr", false);
    assertEquals("uvsq.fr", lsNom.getDomaine());
    assertFalse(lsNom.isTriParIp());
    String expectedNom = String.join(System.lineSeparator(),
        "193.51.25.12 ecampus.uvsq.fr",
        "193.51.25.24 pikachu.uvsq.fr",
        "193.51.31.154 poste.uvsq.fr",
        "193.51.31.90 www.uvsq.fr"
    );
    assertEquals(expectedNom, lsNom.execute(dns));

    ListeDomaineCommande lsIp = new ListeDomaineCommande("uvsq.fr", true);
    assertTrue(lsIp.isTriParIp());
    String expectedIp = String.join(System.lineSeparator(),
        "193.51.25.12 ecampus.uvsq.fr",
        "193.51.25.24 pikachu.uvsq.fr",
        "193.51.31.90 www.uvsq.fr",
        "193.51.31.154 poste.uvsq.fr"
    );
    assertEquals(expectedIp, lsIp.execute(dns));
  }

  /**
   * Verifie l'ajout d'un item via AjouterItemCommande et la gestion d'erreur en cas de doublon
   */
  @Test
  public void testAjouterItemCommande() {
    AdresseIP ip = new AdresseIP("193.51.25.24");
    NomMachine nom = new NomMachine("pikachu.uvsq.fr");
    AjouterItemCommande addOk = new AjouterItemCommande(ip, nom);
    assertEquals(ip, addOk.getAdresseIp());
    assertEquals(nom, addOk.getNomMachine());
    assertNull(addOk.execute(dns));

    Commande addDoublon = new AjouterItemCommande(
        new AdresseIP("193.51.25.90"),
        new NomMachine("www.uvsq.fr")
    );
    assertEquals("ERREUR : Le nom de machine existe deja", addDoublon.execute(dns));
  }

  /**
   * Verifie que QuitterCommande s'execute sans erreur et retourne null
   */
  @Test
  public void testQuitterCommande() {
    Commande quit = new QuitterCommande();
    assertNull(quit.execute(dns));
  }
}
