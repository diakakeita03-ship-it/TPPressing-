/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/*Diaka KEITA
  Mathias THEREZIEN
  Classe AB
 */

package tppressing;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;


public class TPpressing {
    public static void main(String[] args) throws IOException {

        // Tarifs 
        double[][] tabTarifs = {
            {8.0, 12.0, 14.0},   // lavage
            {4.0, 4.2, 4.4},     // sechage
            {3.0, 4.5, 5.25},    // detachage
            {5.0, 5.0, 8.0}      // repassage
        };

        // Creation de l'etablissement
        Etablissement pressing = new Etablissement("PRESSING EPF", tabTarifs);

        // Chargement des fichiers (au premier lancement ils n'existent pas encore)
        try {
            pressing.depuisFichierClients();
            pressing.depuisFichierDepots();
        } catch (FileNotFoundException e) {
            System.out.println("Fichiers introuvables : on demarre avec un pressing vide.");
        }

        // Menu
        Scanner sc = new Scanner(System.in);
        int choix = -1;
        while (choix != 0) {
            System.out.println();
            System.out.println("MENU: ");
            System.out.println("1 : Deposer un vetement");
            System.out.println("2 : Retirer un vetement");
            System.out.println("3 : Lister les depots d'une date");
            System.out.println("4 : Lister les depots d'un client entre deux dates");
            System.out.println("5 : Afficher l'etablissement");
            System.out.println("0 : Quitter");
            System.out.print("Votre choix : ");
            choix = Integer.parseInt(sc.nextLine().trim());

            if (choix == 1) {
                pressing.deposer();
            } else if (choix == 2) {
                pressing.retirer();
            } else if (choix == 3) {
                System.out.print("Date (aaaa-mm-jj) : ");
                LocalDate date = LocalDate.parse(sc.nextLine());
                pressing.lister(date);
            } else if (choix == 4) {
                System.out.print("Nom du client : ");
                String nom = sc.nextLine();
                System.out.print("Telephone du client : ");
                String tel = sc.nextLine();
                System.out.print("Date de debut (aaaa-mm-jj) : ");
                LocalDate debut = LocalDate.parse(sc.nextLine());
                System.out.print("Date de fin (aaaa-mm-jj) : ");
                LocalDate fin = LocalDate.parse(sc.nextLine());
                pressing.lister(nom, tel, debut, fin);
            } else if (choix == 5) {
                pressing.afficher();
            }
        }

        // Sauvegarde avant de quitter
        pressing.versFichierClients();
        pressing.versFichierDepots();
        System.out.println("Donnees sauvegardees. Au revoir.");
    }
}
