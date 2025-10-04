package tp5_3.bean;

import tp5_3.Personne;

public class Manager extends Personne {

    public Manager(String nom, double salaireBase) {
        super(nom, salaireBase);
    }

    public Manager(String nom, double salaireBase, int anciennete) { 
        super(nom, salaireBase, anciennete);
    }

    @Override
    public double calculerSalaire() {
        double salaire = salaireBase * 1.30; 
        salaire += anciennete * 50;         
        return salaire;
    }
}