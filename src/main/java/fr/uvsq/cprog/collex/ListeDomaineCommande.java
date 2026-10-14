package fr.uvsq.cprog.collex;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Commande qui permet de lister les machines d'un domaine, triées par nom ou IP
 */
public class ListeDomaineCommande implements Commande {
  private final String domaine;
  private final boolean triParIp;

  /**
   * Construit une commande de listage des machines d'un domaine
   *
   * @param domaine le nom du domaine à interroger
   * @param triParIp true si le tri doit se faire par adresse IP (-a), false pour trier par nom
   */
  public ListeDomaineCommande(String domaine, boolean triParIp) {
    this.domaine = domaine;
    this.triParIp = triParIp;
  }

  /**
   * Retourne le domaine ciblé par la commande
   *
   * @return le nom de domaine
   */
  public String getDomaine() {
    return domaine;
  }

  /**
   * Indique si la liste doit être triée par adresse IP
   *
   * @return true si l'option -a est activée, false sinon
   */
  public boolean isTriParIp() {
    return triParIp;
  }

  /**
   * Récupère et trie les machines du domaine demandés depuis le DNS
   *
   * @param dns l'instance du serveur DNS
   * @return la liste formatée des machines du domaine (1 par ligne)
   */
  @Override
  public String execute(Dns dns) {
    List<DnsItem> items = new ArrayList<>(dns.getItems(domaine));
    if (triParIp) {
      items.sort(Comparator.comparing(DnsItem::getAdresseIp));
    } else {
      items.sort(Comparator.comparing(item -> item.getNomMachine().getNomMachine()));
    }
    return items.stream()
        .map(DnsItem::toString)
        .collect(Collectors.joining(System.lineSeparator()));
  }
}
