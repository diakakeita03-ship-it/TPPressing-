package tppressing;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */
public class PrestationStandard extends Prestation {
    public PrestationStandard(char categorie) {
        super(categorie);
    }

    @Override
    public String toString() {
        return "Prestation Standard (" + super.toString() + ")";
    }
    
    @Override
    public double detachage(double[][] tabTarifs){
        return tabTarifs[2][colCat()];
        }
    
    @Override
    public double nettoyage (double[][] tabTarifs) {
        return super.nettoyage(tabTarifs)+tabTarifs[3][colCat()]; //+ le repassage
    }
   @Override
public String versFichier(){
    return String.valueOf(getCategorie());
} 
    
}
    
