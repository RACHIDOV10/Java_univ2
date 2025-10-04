package test;

import entities.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille de la bibliothèque : ");
        int n = sc.nextInt();
        sc.nextLine(); 

        Bibliotheque biblio = new Bibliotheque(n);

        biblio.ajouter(new Livre("1984", "George Orwell"));
        biblio.ajouter(new Magazine("Science & Vie", 2025));

        boolean quitter = false;
        while (!quitter) {
            System.out.println("\nMenu :");
            System.out.println("1 - Ajouter un document");
            System.out.println("2 - Afficher tous les documents");
            System.out.println("3 - Supprimer un document");
            System.out.println("4 - Rechercher un document par numéro");
            System.out.println("5 - Afficher tous les auteurs");
            System.out.println("6 - Quitter");
            System.out.print("Choix : ");
            int choix = sc.nextInt();
            sc.nextLine(); // consommer le saut de ligne

            switch (choix) {
                case 1:
                    System.out.print("Type (1=Livre, 2=Magazine) : ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Titre : ");
                    String titre = sc.nextLine();
                    if (type == 1) {
                        System.out.print("Auteur : ");
                        String auteur = sc.nextLine();
                        biblio.ajouter(new Livre(titre, auteur));
                    } else if (type == 2) {
                        System.out.print("Numéro : ");
                        int numero = sc.nextInt();
                        biblio.ajouter(new Magazine(titre, numero));
                    }
                    break;
                case 2:
                    biblio.afficherDocuments();
                    break;
                case 3:
                    System.out.print("Numéro d'enregistrement à supprimer : ");
                    int num = sc.nextInt();
                    Document doc = biblio.document(num);
                    if (doc != null && biblio.supprimer(doc)) {
                        System.out.println("Document supprimé.");
                    } else {
                        System.out.println("Document non trouvé.");
                    }
                    break;
                case 4:
                    System.out.print("Numéro d'enregistrement à rechercher : ");
                    int numR = sc.nextInt();
                    Document d = biblio.document(numR);
                    System.out.println(d != null ? d : "Document non trouvé.");
                    break;
                case 5:
                    biblio.afficherAuteurs();
                    break;
                case 6:
                    quitter = true;
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }
        sc.close();
    }
}