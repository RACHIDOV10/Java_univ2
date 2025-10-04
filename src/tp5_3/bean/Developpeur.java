package tp5_3.bean;

import tp5_3.Personne;

public class Developpeur extends Personne {

    public Developpeur(String nom, double salaireBase) {
        super(nom, salaireBase);
    }

    public Developpeur(String nom, double salaireBase, int anciennete) { 
        super(nom, salaireBase, anciennete);
    }

    @Override
    public double calculerSalaire() {
        double salaire = salaireBase * 1.10; 
        salaire += anciennete * 20;        
        return salaire;
    }
}
