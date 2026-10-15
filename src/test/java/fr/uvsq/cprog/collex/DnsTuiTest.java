package fr.uvsq.cprog.collex;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/**
 * Tests unitaires pour la classe DnsTUI.
 */
public class DnsTuiTest {

  /**
   * Vérifie que nextCommande retourne bien le bon type de Commande pour chaque saisie valide.
   */
  @Test
  public void testNextCommandeValides() {
    String input = String.join("\n",
        "www.uvsq.fr",
        "193.51.31.90",
        "ls uvsq.fr",
        "ls -a uvsq.fr",
        "add 193.51.25.24 pikachu.uvsq.fr",
        "quit"
    );
    ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
    ByteArrayOutputStream outBytes = new ByteArrayOutputStream();
    PrintStream out = new PrintStream(outBytes, true, StandardCharsets.UTF_8);

    DnsTUI tui = new DnsTUI(in, out);

    assertInstanceOf(RechercheIpCommande.class, tui.nextCommande());
    assertInstanceOf(RechercheNomCommande.class, tui.nextCommande());
    assertInstanceOf(ListeDomaineCommande.class, tui.nextCommande());
    assertInstanceOf(ListeDomaineCommande.class, tui.nextCommande());
    assertInstanceOf(AjouterItemCommande.class, tui.nextCommande());
    assertInstanceOf(QuitterCommande.class, tui.nextCommande());
  }

  /**
   * Vérifie la gestion des commandes mal formées ou invalides dans parseCommande.
   */
  @Test
  public void testParseCommandeInvalides() {
    DnsTUI tui = new DnsTUI();
    Commande cmdLsInvalide = tui.parseCommande("ls");
    assertNotNull(cmdLsInvalide);
    assertTrue(cmdLsInvalide.execute(null).startsWith("ERREUR"));

    Commande cmdAddInvalide = tui.parseCommande("add 193.51.25.24");
    assertNotNull(cmdAddInvalide);
    assertTrue(cmdAddInvalide.execute(null).startsWith("ERREUR"));

    Commande cmdInconnue = tui.parseCommande("invalide");
    assertNotNull(cmdInconnue);
    assertTrue(cmdInconnue.execute(null).startsWith("ERREUR"));
  }

  /**
   * Vérifie que la méthode affiche écrit correctement le résultat sur le flux de sortie.
   */
  @Test
  public void testAffiche() {
    ByteArrayInputStream in = new ByteArrayInputStream(new byte[0]);
    ByteArrayOutputStream outBytes = new ByteArrayOutputStream();
    PrintStream out = new PrintStream(outBytes, true, StandardCharsets.UTF_8);

    DnsTUI tui = new DnsTUI(in, out);
    tui.affiche("193.51.31.90");
    assertTrue(outBytes.toString(StandardCharsets.UTF_8).contains("193.51.31.90"));
  }
}
