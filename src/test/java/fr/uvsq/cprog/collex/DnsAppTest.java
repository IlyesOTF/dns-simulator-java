package fr.uvsq.cprog.collex;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/**
 * Classe de test pour DnsApp
 */
public class DnsAppTest {

  /**
   * Teste l'execution d'une recherche suivi de la commande quit dans run()
   *
   * @throws IOException en cas d'erreure lecture du fichier DNS
   */
  @Test
  public void testRun() throws IOException {
    String saisie = "www.uvsq.fr\nquit\n";
    InputStream in = new ByteArrayInputStream(saisie.getBytes(StandardCharsets.UTF_8));
    Dns dns = new Dns();
    DnsTUI tui = new DnsTUI(in, System.out);

    DnsApp app = new DnsApp(dns, tui);
    app.run();

    assertNotNull(dns.getItem(new NomMachine("www.uvsq.fr")));
  }
}
