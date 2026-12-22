/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */
public class PrestationIntensive extends PrestationStandard {
    private int typeTache;
    private static final double[] MAJORATIONS= {0.10, 0.20, 0.30, 0.40};
    
  public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }
    @Override
  public String toString(){
  String tache;
        switch (typeTache) {
            case 1:
                tache = "sueur"; 
                break;
            case 2:
                tache = "vin"; 
                break;
            case 3:
                tache = "graisse"; 
                break;
            case 4:
                tache = "encre"; 
                break;
            default:
                tache = "tache inconnue";
                break;
           }
        return "Prestation Intensive (" + super.toString() + ", type de tache : " + tache + ")";
    }
    @Override
  public double lavage(double[][] tabTarifs){
      return super.lavage(tabTarifs)*(1.0+MAJORATIONS[typeTache-1]); //-1 pour la valeur dans tableau
        }
  
    @Override
  public double detachage(double[][] tabTarifs){
      return super.detachage(tabTarifs)*(1.0+MAJORATIONS[typeTache-1]);
  }
  @Override
public String versFichier(){
    return super.versFichier() + " : " + typeTache;
}
}
