package fr.uvsq.cprog.collex;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * Représente le serveur DNS qui gere la base de données des machines
 */
public class Dns {
  private final Map<AdresseIP, DnsItem> itemsByIp;
  private final Map<NomMachine, DnsItem> itemsByNom;
  private final Path dbPath;

  /**
   * Construit le DNS en lisant le chemin du fichier depuis config.properties.
   *
   * @throws IOException en cas d'erreur de lecture du fichier de propriétés ou de la base
   */
  public Dns() throws IOException {
    this(loadDbPathFromProperties());
  }

  /**
   * Construit le DNS à partir d'un chemin de fichier spécifique et charge la base.
   *
   * @param dbPath le chemin vers le fichier texte de la base de données
   * @throws IOException en cas d'erreur de lecture du fichier
   */
  public Dns(Path dbPath) throws IOException {
    this.dbPath = dbPath;
    this.itemsByIp = new HashMap<>();
    this.itemsByNom = new HashMap<>();
    loadDatabase();
  }

  /**
   * Lit le fichier config.properties pour récupérer le chemin du fichier de base de données
   *
   * @return le chemin (le path) vers le fichier texte du DNS
   * @throws IOException si le fichier de proprietés ou la clé dns.file est introuvable
   */
  private static Path loadDbPathFromProperties() throws IOException {
    Properties props = new Properties();
    try (InputStream in = Dns.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (in == null) {
        throw new IOException("Fichier config.properties introuvable dans le classpath.");
      }
      props.load(in);
    }
    String fileName = props.getProperty("dns.file");
    if (fileName == null || fileName.isBlank()) {
      throw new IOException("Propriété 'dns.file' manquante dans config.properties.");
    }
    return Paths.get(fileName.trim());
  }

  /**
   * Charge les entrées DNS depuis le fichier texte en mémoire dans les collections Map
   *
   * @throws IOException en cas d'erreur penndant lecture du fichier
   */
  private void loadDatabase() throws IOException {
    if (!Files.exists(dbPath)) {
      return;
    }
    List<String> lines = Files.readAllLines(dbPath, StandardCharsets.UTF_8);
    for (String line : lines) {
      String trimmed = line.trim();
      if (trimmed.isEmpty()) {
        continue;
      }
      String[] parts = trimmed.split("\\s+");
      if (parts.length != 2) {
        throw new IllegalArgumentException("Ligne invalide dans la base DNS : " + line);
      }
      NomMachine nom = new NomMachine(parts[0]);
      AdresseIP ip = new AdresseIP(parts[1]);
      DnsItem item = new DnsItem(ip, nom);
      itemsByIp.put(ip, item);
      itemsByNom.put(nom, item);
    }
  }

  /**
   * Sauvegarde l'ensemble des entrées DNS actuelles dans le .txt
   *
   * @throws IOException en cas d'erreur pendant l'écriture dans le .txt
   */
  private void saveDatabase() throws IOException {
    List<String> lines = itemsByNom.values().stream()
        .sorted(Comparator.comparing(DnsItem::getNomMachine))
        .map(item -> item.getNomMachine().toString() + " " + item.getAdresseIp().toString())
        .collect(Collectors.toList());
    Files.write(dbPath, lines, StandardCharsets.UTF_8);
  }

  /**
   * Recherche un item DNS à partir d'une adresse IP
   *
   * @param ip l'adresse IP recherchée
   * @return l'item correspondant ou null s'il n'existe pas
   */
  public DnsItem getItem(AdresseIP ip) {
    return itemsByIp.get(ip);
  }

  /**
   * Recherche un item DNS à partir d'un nom de machine
   *
   * @param nom le nom qualifié de la machine recherchée
   * @return l'item correspondant ou null s'il n'existe pas
   */
  public DnsItem getItem(NomMachine nom) {
    return itemsByNom.get(nom);
  }

  /**
   * Retourne la liste des items d'un domaine donné, triée par nom de machine
   *
   * @param domaine le nom de domaine (ex: uvsq.fr)
   * @return la liste des items appartenant à ce domaine
   */
  public List<DnsItem> getItems(String domaine) {
    if (domaine == null) {
      return new ArrayList<>();
    }
    String trimmedDomaine = domaine.trim();
    return itemsByNom.values().stream()
        .filter(item -> item.getNomMachine().getNomDomaine().equals(trimmedDomaine))
        .sorted(Comparator.comparing(item -> item.getNomMachine().getNomMachine()))
        .collect(Collectors.toList());
  }

  /**
   * Ajoute une nouvelle machine dans le DNS et met à jour le fichier texte
   *
   * @param ip l'adresse IP de la machine
   * @param nom le nom qualifié de la machine
   * @throws IllegalArgumentException si l'adresse IP ou le nom de machine existe deja
   * @throws IOException en cas d'erreur d'écriture dans le fichier
   */
  public void addItem(AdresseIP ip, NomMachine nom) throws IOException {
    if (itemsByNom.containsKey(nom)) {
      throw new IllegalArgumentException("ERREUR : Le nom de machine existe deja");
    }
    if (itemsByIp.containsKey(ip)) {
      throw new IllegalArgumentException("ERREUR : L'adresse IP existe deja");
    }
    DnsItem newItem = new DnsItem(ip, nom);
    itemsByIp.put(ip, newItem);
    itemsByNom.put(nom, newItem);
    saveDatabase();
  }
}
