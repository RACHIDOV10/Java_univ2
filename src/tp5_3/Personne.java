package tp5_3;

public abstract class Personne {
    protected final String nom;
    protected final double salaireBase;
    protected int anciennete; 
    public Personne(String nom, double salaireBase) {
        this.nom = nom;
        this.salaireBase = salaireBase;
        this.anciennete = 0; 
    }

    public Personne(String nom, double salaireBase, int anciennete) { 
        this.nom = nom;
        this.salaireBase = salaireBase;
        this.anciennete = anciennete;
    }

    public abstract double calculerSalaire();

    public void affiche() {
        System.out.printf("Je suis %s, salaire = %.2f%n", nom, calculerSalaire());
    }
}