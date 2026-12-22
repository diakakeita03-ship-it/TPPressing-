/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tppressing;

/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */
public class Client {
    private String nom;
    private String tel;
    private String email;
           
public Client (String nom, String tel){
      this.nom=nom;
      this.tel=tel;
    }
    
public Client (String nom, String tel, String email){
      this(nom, tel);
      this.email=email;  
    }
        
    @Override
 public String toString(){
     String a = "nom: "+nom+"; telephone: "+tel;
     if (email!=null){a=a+"; email: "+email;}
     return a;
    }
    
 public boolean placerApres(Client autre){
   int comparerNom=(this.nom.compareTo(autre.nom));
   if (comparerNom>0){ return true; }
   else if (comparerNom<0){return false;}
   else { return this.tel.compareTo(autre.tel) > 0;}
 }
public String getNom() {return this.nom;}

public String getTel() {return this.tel;}

public String getEmail() {return this.email;}

public String versFichier(){
    if(email !=null){
        return nom+" : "+tel+" : "+email;
    }
    return nom+" : "+tel;
        
}
}

