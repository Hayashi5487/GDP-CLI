/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cli.gdp;

/**
 *
 * @author hayas
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class CLIGDP {
    
   private static final String FICHIER_SAUVEGARDE = "depenses.csv";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Depense> depenses = chargerDepenses();
        int choix;

        do {
            afficherMenu();
            System.out.print("Quel est votre choix ? : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Veuillez entrer un numero valide");
                scanner.next();
                System.out.print("Quel est votre choix ? :");
            }
            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    ajouterDepense(scanner, depenses);
                    break;
                case 2:
                    afficherDepenses(depenses);
                    break;
                case 3:
                    afficherTotal(depenses);
                    break;
                case 4:
                    filtrerParCategorie(scanner, depenses);
                    break;
                case 5:
                    sauvegarderDepenses(depenses);
                    break;
                case 0:
                    sauvegarderDepenses(depenses);
                    System.out.println("Au revoir");
                    break;
                default:
                    System.out.println("Option inconnue, reessayez.");
                    break;
            }
            System.out.println();
        } while (choix != 0);

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println("Gestionnaire de Depenses");
        System.out.println("1 : Ajouter une depense");
        System.out.println("2 : Afficher toutes les depenses");
        System.out.println("3 : Afficher le total des depenses");
        System.out.println("4 : Filtrer par categorie");
        System.out.println("5 : Sauvegarder maintenant");
        System.out.println("0 : Quitter et sauvegarder");
    }

    private static void ajouterDepense(Scanner scanner, ArrayList<Depense> depenses) {
        double montant = lireMontant(scanner);

        System.out.print("Categorie : ");
        String categorie = nettoyerChampCsv(scanner.nextLine());

        System.out.print("Description : ");
        String description = nettoyerChampCsv(scanner.nextLine());

        Depense nouvelleDepense = new Depense(montant, categorie, description);
        depenses.add(nouvelleDepense);
        System.out.println("Depense ajoutee avec succes");
    }

    private static double lireMontant(Scanner scanner) {
        while (true) {
            System.out.print("Montant : ");
            String saisie = scanner.nextLine().trim().replace(',', '.');
            try {
                double montant = Double.parseDouble(saisie);
                if (montant < 0) {
                    System.out.println("Le montant doit etre positif");
                } else {
                    return montant;
                }
            } catch (NumberFormatException e) {
                System.out.println("Montant invalide, entrez un nombre");
            }
        }
    }

    private static String nettoyerChampCsv(String texte) {
        return texte.trim().replace(';', ',');
    }

    private static void afficherDepenses(ArrayList<Depense> depenses) {
        if (depenses.isEmpty()) {
            System.out.println("Aucune depense enregistree");
            return;
        }
        System.out.println("Liste des depenses");
        for (int i = 0; i < depenses.size(); i++) {
            System.out.println((i + 1) + ". " + depenses.get(i));
        }
    }

    private static void afficherTotal(ArrayList<Depense> depenses) {
        double total = 0;
        for (Depense d : depenses) {
            total += d.getMontant();
        }
        System.out.printf("Total des depenses : %.2f euros%n", total);
    }

    private static void filtrerParCategorie(Scanner scanner, ArrayList<Depense> depenses) {
        if (depenses.isEmpty()) {
            System.out.println("Aucune depense enregistree");
            return;
        }
        System.out.print("Categorie a rechercher : ");
        String recherche = scanner.nextLine().trim();

        boolean trouvee = false;
        System.out.println("Depenses dans la categorie '" + recherche + "'");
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

    private static void sauvegarderDepenses(ArrayList<Depense> depenses) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FICHIER_SAUVEGARDE))) {
            for (Depense d : depenses) {
                String ligne = String.format(
                        Locale.US,
                        "%s;%.2f;%s;%s",
                        d.getDate(),
                        d.getMontant(),
                        nettoyerChampCsv(d.getCategorie()),
                        nettoyerChampCsv(d.getDescription())
                );
                writer.write(ligne);
                writer.newLine();
            }
            System.out.println("Donnees sauvegardees dans " + FICHIER_SAUVEGARDE);
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    private static ArrayList<Depense> chargerDepenses() {
        ArrayList<Depense> liste = new ArrayList<>();
        File fichier = new File(FICHIER_SAUVEGARDE);
        if (!fichier.exists()) {
            return liste;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fichier))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                String[] parties = ligne.split(";", 4);
                if (parties.length == 4) {
                    LocalDate date = LocalDate.parse(parties[0].trim());
                    double montant = Double.parseDouble(parties[1].trim());
                    String categorie = parties[2].trim();
                    String description = parties[3].trim();
                    liste.add(new Depense(montant, categorie, description, date));
                }
            }
            if (!liste.isEmpty()) {
                System.out.println(liste.size() + " depense(s) chargee(s) depuis " + FICHIER_SAUVEGARDE);
            }
        } catch (Exception e) {
            System.out.println("Impossible de charger certaines lignes de " + FICHIER_SAUVEGARDE);
        }
        return liste;
    }
}