package tp4_1;

public class compte {
    private static int compteur = 0;
    private final int numero;
    protected double solde;

    public compte(double soldeInit) {
        this.numero = ++compteur;
        this.solde = soldeInit;
    }

    public int getNumero() { return numero; }
    public double getSolde() { return solde; }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Compte #" + numero + " : dépôt de " + montant);
        }
    }

    public void retirer(double montant) {
        if (montant > 0 && solde >= montant) {
            solde -= montant;
            System.out.println("Compte #" + numero + " : retrait de " + montant);
        } else {
            System.out.println("Compte #" + numero + " : retrait impossible (solde insuffisant)");
        }
    }

    public void afficherDetails() {
        System.out.println("Compte #" + numero + " — solde = " + solde);
    }
}
