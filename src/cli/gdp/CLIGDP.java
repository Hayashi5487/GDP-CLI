/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cli.gdp;

/**
 *
 * @author hayas
 */

import java.util.ArrayList;
import java.util.Scanner;


public class CLIGDP {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Depense> depenses = new ArrayList<>();
        int choix;
        
        do {
            afficherMenu();
            System.out.print("Quel est votre choix ? : ");
            
            while (!sc.hasNextInt()) {
                System.out.println("Veuillez entrer un numero valide");
                sc.next();
                System.out.print("Quel est votre choix ? ");
            }
            choix = sc.nextInt();
            sc.nextLine();
            
            switch (choix){
                case 1:
                    ajouterDepense(sc, depenses);
                    break;
                case 2:
                    afficherDepenses(depenses);
                    break;
                case 3:
                    afficherTotal(depenses);
                    break;
                case 4:
                    filtrerParCategorie(sc, depenses);
                    break;
                case 0:
                    System.out.println("Au revoir");
                    break;
                default:
                    System.out.println("Option inconnue, reessayez");
                    break;
            }
            System.out.println();
        }
        while (choix != 0);
        sc.close();
    }
    private static void afficherMenu() {
        
        System.out.println("Gestionnaire de depenses");
        System.out.println("1 : Ajouter une depense");
        System.out.println("2 : Afficher toutes les depenses");
        System.out.println("3 : Afficher le total des depenses");
        System.out.println("4 : Filtrer par categorie");
        System.out.println("0 : quitter");
    }
    
    private static void ajouterDepense(Scanner sc, ArrayList<Depense> depenses) {
        System.out.println("Montant : ");
        while (!sc.hasNextDouble()) {
            System.out.println("Montant invalide, entrer un nombre : ");
            sc.next();
        }
        double montant = sc.nextDouble();
        sc.nextLine();
        
        System.out.println("Categorie : ");
        String categorie = sc.nextLine().trim();
        
        System.out.print("Description : ");
        String description = sc.nextLine().trim();
        
        Depense nouvelleDepense = new Depense(montant, categorie, description);
        depenses.add(nouvelleDepense);
        System.out.println("Depense ajoutee avec succes");
    }
    
    private static void afficherDepenses(ArrayList<Depense> depenses) {
        if (depenses.isEmpty()) {
        System.out.println("Aucune depense enregistre");
        return;
    }
        System.out.println("Liste des depenses : ");
        for (int i = 0; i < depenses.size(); i++) {
            System.out.println((i+1) + ". " + depenses.get(i));
        }
    }
    
    private static void afficherTotal(ArrayList<Depense> depenses) {
        double total = 0;
        for (Depense d : depenses) {
            total += d.getMontant();
        }
        System.out.printf("Total des depenses : %.2f euros%n", total);
    }
    
    private static void filtrerParCategorie(Scanner sc, ArrayList<Depense> depenses) {
        if (depenses.isEmpty()) {
            System.out.println("Aucune depense enregistree");
            return;
        }
        System.out.println("Categorie a chercher : ");
        String recherche = sc.nextLine().trim();
        
        boolean trouvee = false;
        System.out.println("Depenses dans la categorie" + recherche);
        for (Depense d : depenses) {
            if (d.getCategorie().equalsIgnoreCase(recherche)) {
                System.out.println("- " + d);
                trouvee = true;
            }
        }
        if (!trouvee) {
            System.out.println("Aucune depense trouvee pour cette categorie");
        }
    }
}
