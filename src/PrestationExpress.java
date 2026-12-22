/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */
public class PrestationExpress extends Prestation {
   
    private boolean repassage;

    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    @Override
    public String toString() {
        String rep = repassage ? "avec repassage" : "sans repassage";
        return "Prestation Express (" + super.toString() + ", " + rep + ")";
    }
    
    @Override
    public double nettoyage(double[][] tabTarifs){
        double prix= super.nettoyage(tabTarifs);
        if(repassage){prix=prix+tabTarifs[3][colCat()]; 
        }
        return prix;
    }
    @Override
    public String versFichier(){
    return getCategorie() + " : " + repassage;
    }
}
    
