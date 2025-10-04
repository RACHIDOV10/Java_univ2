package tp4_3;

public class Vehicule {
    private static int compteur = 0;
    protected final int id;
    protected String modele;

    public Vehicule(String modele) {
        this.id = ++compteur;
        this.modele = modele;
    }

    @Override
    public String toString() {
        return "Vehicule#" + id + " [" + modele + "]";
    }
}