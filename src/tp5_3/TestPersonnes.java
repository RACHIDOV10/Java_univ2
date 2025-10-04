package tp5_3;

import tp5_3.bean.Manager;
import tp5_3.bean.Developpeur;

import java.util.ArrayList;
import java.util.List;


public class TestPersonnes {
    public static void main(String[] args) {
        List<Personne> equipe = new ArrayList<>();

        equipe.add(new Developpeur("Ali", 2000, 2));
        equipe.add(new Manager("Hamid", 3000, 5));
        equipe.add(new Developpeur("Hanane", 2200, 3));

        Utils.listerPersonnes(equipe);

        System.out.println("\n=== Test extension : ajouter Developpeur uniquement ===");
        List<Personne> listePers = new ArrayList<>();
        Utils.ajouterDeveloppeur(listePers, new Developpeur("Rachid", 2100, 1));
        Utils.listerPersonnes(listePers);
    }
}