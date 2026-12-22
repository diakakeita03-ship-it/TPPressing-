/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */
import java.time.LocalDateTime;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.time.LocalDate;

public class Etablissement {
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client [] tabClients;
    private Depot []  tabDepots;
    private double [][] tabTarifs;
    private static final int MAX_CLIENTS=100;
    private static final int MAX_DEPOTS=100;
    private static final String FICH_CLIENTS = "clients.txt";
    private static final String FICH_DEPOTS = "depots.txt";
    
    
    public Etablissement (String nom, double[][] tabTarifs){
        this.nom=nom;
        this.tabTarifs=tabTarifs;
        this.nbreClients= 0;
        this.nbreDepots=0;
        this.tabClients=new Client [MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }
    
    public void afficher(){
         System.out.println("Etablissement: "+nom);
         System.out.println("Nombre de clients: "+nbreClients);
           for (int i = 0; i < nbreClients; i++) {
             System.out.println( (i+1) +")" + tabClients[i]);
           }
         System.out.println("Nombre de depots: "+nbreDepots);
            for(int i=0; i < nbreDepots; i++){
                System.out.println((i+1) + ")"+ tabDepots[i]);
            }    
    }
    
    public Client rechercher(String nom, String tel) {
    for (int i = 0; i < nbreClients; i++) {
        if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) 
            {return tabClients[i];}
        }
       return null;
    }
    
    public Client ajouter (String nom, String tel) {
      if (nbreClients >= MAX_CLIENTS) {
         return null;
        }
    Client c = new Client(nom, tel);
    int a = nbreClients;
       while (a > 0 && tabClients[a-1].placerApres(c)) {
          tabClients[a] = tabClients[a-1];
          a--;
       }
    tabClients[a] = c;
    nbreClients++;
    return c; 
    }
    
    public Client ajouter(String nom, String tel, String email) {
    if (nbreClients >= MAX_CLIENTS) {
        return null;
    }
    Client c = new Client(nom, tel, email);
    int a = nbreClients;
    while (a > 0 && tabClients[a-1].placerApres(c)) {
          tabClients[a] = tabClients[a-1];
          a--;
          }
    tabClients[a] = c;
    nbreClients++;
    return c; 
    }
    
    private double ajtD(Client client, Prestation prest){
        if (nbreDepots>=MAX_DEPOTS){
          System.out.println("Le maximum de Depots a été atteint.");
          return 0.0;
        }
        
        
        double prix=prest.nettoyage(tabTarifs);
        int b= nbreDepots+1;
        LocalDateTime dateDepot = LocalDateTime.now();
        
        Depot numero= new Depot(b, client, prest, prix, dateDepot);
        
        //trier par date croissante
        int i = nbreDepots - 1;
        while (i >= 0 && tabDepots[i].getDateD().isAfter(dateDepot)) {
           tabDepots[i + 1] = tabDepots[i];
          i--;
          }
        
        tabDepots[i+1]=numero;
        nbreDepots++;
        return prix;
    }
   
    //Les 3 méthodes ajouter
    // express (oui ou non repassage)
    public double ajouter(Client client, char categorie, boolean repassage) {
        Prestation prest = new PrestationExpress(categorie, repassage);
        return ajtD(client, prest);
    }

    // standard
    public double ajouter(Client client, char categorie) {
        Prestation prest = new PrestationStandard(categorie);
        return ajtD(client, prest);
    }

    // intensive (typeTache)
    public double ajouter(Client client, char categorie, int typeTache) {
        Prestation prest = new PrestationIntensive(categorie, typeTache);
        return ajtD(client, prest);
    }
    
    
    //FICHIER 
    
    //LES CLIENTS
   public void versFichierClients() throws IOException {
        FileWriter fich = new FileWriter(FICH_CLIENTS); // ouverture d'un fichier en écriture
        for (int i = 0; i < nbreClients; i++) {
            Client c = tabClients[i];
            String ligne = c.versFichier();
            fich.write(ligne + System.lineSeparator()); // écriture dans le fichier
        }
        fich.close(); //fermeture du fichier
    }

    public void depuisFichierClients() throws FileNotFoundException, IOException {
        FileReader fich = new FileReader(FICH_CLIENTS); // ouverture du fichier en lecture 
        BufferedReader br = new BufferedReader(fich);
        String ligne = br.readLine();
 
        nbreClients = 0;
        while (ligne != null) { // tant qu'on est pas a la fin du fichier 
            String[] tab = ligne.split(" : ");
            Client c;
            if (tab.length == 2) {
                c = new Client(tab[0], tab[1]);
            } else {
                c = new Client(tab[0], tab[1], tab[2]);
            }
            tabClients[nbreClients] = c;
            nbreClients++;
            ligne = br.readLine();
 
        }
        fich.close(); // fermeture du fichier
    }
    
    //LES DEPOTS
    public void versFichierDepots() throws IOException {
    FileWriter fich = new FileWriter(FICH_DEPOTS); // ouverture du fichier en écriture

    for (int i = 0; i < nbreDepots; i++) {
        Depot d = tabDepots[i];
        String ligne = d.versFichier();
        fich.write(ligne + System.lineSeparator());
    }
    fich.close(); // fermeture du fichier
    }
    
    public void depuisFichierDepots() throws FileNotFoundException, IOException {
    FileReader fich = new FileReader(FICH_DEPOTS); // ouverture 
    BufferedReader br = new BufferedReader(fich);
    nbreDepots = 0;

    String l1 = br.readLine();
    while (l1 != null) { // tant qu'on n'est pas à la fin du fichier

        // Ligne 1: numéro, date de dépôt, date de récupération
        String[] t1 = l1.split(" : ");
        int num = Integer.parseInt(t1[0]);
        LocalDateTime dateD = LocalDateTime.parse(t1[1]);

        // Ligne 2 : nom et téléphone
        String[] t2 = br.readLine().split(" : ");
        Client c = rechercher(t2[0], t2[1]);
        if (c == null) { // client absent du tableau : on l'ajoute
            c = ajouter(t2[0], t2[1]);
        }

        // Ligne 3 : catégorie, (repassage ou type de tache), prix
        String[] t3 = br.readLine().split(" : ");
        char cat = t3[0].charAt(0);
        Prestation p;
        double prix;
        if (t3.length == 2) {
            // 2 éléments : catégorie + prix= standard
            p = new PrestationStandard(cat);
            prix = Double.parseDouble(t3[1]);
        } else if (t3[1].equals("true") || t3[1].equals("false")) {
            // 2e élément booléen= express
            p = new PrestationExpress(cat, Boolean.parseBoolean(t3[1]));
            prix = Double.parseDouble(t3[2]);
        } else {
            // 2e élément = nombre = intensive (type de tache)
            p = new PrestationIntensive(cat, Integer.parseInt(t3[1]));
            prix = Double.parseDouble(t3[2]);
        }

        // création du dépôt, avec la date de récupération s'il y en a 
        Depot d = new Depot(num, c, p, prix, dateD);
        if (t1.length > 2) {
            d.setDateR(LocalDateTime.parse(t1[2]));
        }
        tabDepots[nbreDepots] = d;
        nbreDepots++;

        l1 = br.readLine(); // dépôt suivant
    }
    fich.close(); // fermeture du fichier
}
    
    
    
    
    //LES METHODES DEPOSER ET RETIRER
    public void deposer(){
        Scanner sc= new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom= sc.nextLine();
        System.out.print("Telephone du client : ");
        String tel= sc.nextLine();
        
        Client client=rechercher(nom,tel); //Si le client n'existe pas deja
        if (client==null){
            System.out.println("Email du client (laisser vide si aucun):"); //mail ou sans mail
            String email=sc.nextLine();
            if(email.isEmpty()){
                client=ajouter(nom,tel);
                }
            else{ client=ajouter(nom,tel,email);}
            
            if (client == null) {
            System.out.println("Impossible d'ajouter le client : tableau plein.");
            return;
             }
        }
            
        String autre = "oui";
        while (autre.equals("oui")) {
        System.out.println("Type de prestation (1 : express, 2 : standard, 3 : intensive)");
        int choix = Integer.parseInt(sc.nextLine());
         
            System.out.println("Type de vetements (A: leger, B: moyen, C: lourd)");
            char type= sc.nextLine().toUpperCase().charAt(0);
          
            double prix;
    if (choix == 1) {
        System.out.println("Repassage ? (oui ou non)");
        boolean rep = sc.nextLine().trim().toLowerCase().equals("oui");
        prix = ajouter(client, type, rep);
    } else if (choix == 2) {
        prix = ajouter(client, type);
    } else {
        System.out.println("Type de tache (1 : sueur, 2 : vin, 3 : graisse, 4 : encre)");
        int tache = Integer.parseInt(sc.nextLine().trim());
        prix = ajouter(client, type, tache);
    }
    System.out.println("Depot enregistre, prix : " + prix + " euros");

    System.out.println("Autre vetement ? (oui ou non)");
    autre = sc.nextLine().trim().toLowerCase();
    }
}
            
            
    
        
    public void retirer(){ 
        Scanner sc= new Scanner(System.in);
        
        System.out.print("Nom du client : ");
        String nom= sc.nextLine();
        
        System.out.print("Telephone du client : ");
        String tel= sc.nextLine();
        
        Client client=rechercher(nom,tel);
        if (client==null){
            System.out.println("Ce client est introuvable");
            return;
        }
    
        
        boolean trouve=false;
        System.out.println("Vetements a recuperer :");
        for (int i=0; i<nbreDepots; i++){
            Depot D=tabDepots[i];
            if( D.getClient().getNom().equals(client.getNom())
                && D.getClient().getTel().equals(client.getTel())
                &&D.getDateR()==null){     /*pas de date=pas récupérée*/
                     System.out.println(D);
                     D.retirer();
                     trouve=true;
            }
        }
        if(!trouve){
            System.out.println("Aucun vetement a recuperer");
        }
    }      



//LES METHODES LISTER

    //LISTE depots
public void lister(LocalDate dateD){
    boolean trouve=false;
    for (int i=0; i<nbreDepots; i++){
        Depot d=tabDepots[i];
        if (d.getDateD().toLocalDate().equals(dateD)){ //meme jour ?
            System.out.println(d);
            trouve=true;
        }
    } 
      if (!trouve){System.out.println("Aucun depot n'a ete trouve a cette date.");}
       
}

public void lister (String nom, String tel, LocalDate dateDeb, LocalDate dateFin){
  boolean trouve=false;
  
  for (int i=0; i<nbreDepots;i++){
      Depot d=tabDepots[i];
      boolean mmClient=d.getClient().getNom().equals(nom)&&d.getClient().getTel().equals(tel);
      boolean itvDate=!d.getDateD().toLocalDate().isBefore(dateDeb)&& !d.getDateD().toLocalDate().isAfter(dateFin);
      if (mmClient&&itvDate){
          System.out.println(d);
          trouve=true;
        }
   }
   if(!trouve){System.out.println("Aucun depot n'a ete trouve pour ce client a ces dates.");}
}


}
