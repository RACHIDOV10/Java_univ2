package tp4_2;

import java.util.ArrayList;

public class Zoo {
    private String nom;
    private ArrayList<Animal> animaux;

    public Zoo(String nom) {
        this.nom = nom;
        this.animaux = new ArrayList<>();
    }

    public void ajouterAnimal(Animal a) {
        animaux.add(a);
    }

    public void afficherAnimaux() {
        System.out.println("Zoo " + nom + " contient :");
        for (Animal a : animaux) {
            System.out.println(" • " + a);
        }
    }
}