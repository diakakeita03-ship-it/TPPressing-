/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */
public abstract class Prestation { // Abstraite : on ne crée pas de Prestation seule, seulement Express, Standard ou Intensive.
    private char categorie ;
    public Prestation (char categorie){
        this.categorie=categorie;
    }
    
    public char getCategorie(){
        return categorie;
   }
    
   @Override 
    public String toString(){ // Non abstraite : les sous-classes la complètent avec super.toString()
        return "Catégorie :" + categorie;
    }
    
    protected int colCat(){ // Non abstraite : elle ne dépend que de la catégorie, commune à tt les prestation
        if (categorie=='A'){return 0;}
        else if (categorie=='B'){return 1;}
        else {return 2;}
    }
    
 public double lavage(double[][] tabTarifs) {// Non abstraite : même calcul pour toutes les prestations (Intensive la redéfinit pour majoration)
    return tabTarifs[0][colCat()];
 }
    
public double sechage(double[][] tabTarifs){// Non abstraite : identique pour toutes les prestations
    return tabTarifs[1][colCat()];
 }

public double detachage(double[][] tabTarifs){ // Non abstraite : retourne 0 par défaut, Standard la redéfinit
    return 0.0;
}
    
public double nettoyage(double[][] tabTarifs){ // Non abstraite : calcul commun
    return detachage(tabTarifs)+sechage(tabTarifs)+lavage(tabTarifs);
}
public abstract String versFichier(); // Abstraite : dépend du type de prestation, il n'existe pas de version commune  
}
