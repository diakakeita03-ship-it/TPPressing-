/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */
package tppressing;
import java.time.LocalDateTime;

public class Depot {
   private int num;
   private Client client;
   private Prestation prest;
   private double prix;
   private LocalDateTime dateD;
   private LocalDateTime dateR;
   
   public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateR = null; //pas de date de retour
   }
   
    public String toString(){
        String recuperation;
        if (dateR != null) {
            recuperation = "récupéré le " + dateR;
        } else {
            recuperation = "non récupéré";
        } 
        return "Depot numéro " + num + " | Client : " + client + " | " + prest + " | Prix : " + prix + " € | Depot : " + dateD + " | " + recuperation ;
     }
  
   public LocalDateTime getDateD() {
    return this.dateD;
    }
   public Client getClient() {
    return this.client;
    } 

   public LocalDateTime getDateR() {
    return this.dateR;
   }
   
   public void setDateR(LocalDateTime dateR) {
    this.dateR = dateR;
}

   public void retirer(){
       this.dateR=LocalDateTime.now();
   }
   
   public String versFichier(){
    String l1 = num + " : " + dateD;
    if (dateR != null) {
        l1 = l1 + " : " + dateR;
    }
    String l2 = client.getNom() + " : " + client.getTel();
    // Locale.US pour avoir un point et pas une virgule
    String l3 = prest.versFichier() + " : " + String.format(java.util.Locale.US, "%.2f", prix);
    return l1 + System.lineSeparator() + l2 + System.lineSeparator() + l3;
}
     
   
}

   
   
 
           
           
           
    
       
           
       
