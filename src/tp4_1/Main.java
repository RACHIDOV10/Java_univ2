package tp4_1;

public class Main {
    public static void main(String[] args) {
        compte compte1 = new compte(1000);
        CompteEpargne ce = new CompteEpargne(500, 3);
        CompteCourant cc = new CompteCourant(200, 300);

        compte1.afficherDetails();
        compte1.deposer(200);
        compte1.retirer(1500);
        compte1.afficherDetails();
        System.out.println();

        ce.afficherDetails();
        ce.appliquerInterets();
        ce.retirer(100);
        ce.afficherDetails();
        System.out.println();

        cc.afficherDetails();
        cc.retirer(400);
        cc.afficherDetails();
        cc.retirer(200);
        cc.afficherDetails();
        System.out.println();

        compte poly = new CompteEpargne(100, 5);
        poly.afficherDetails();
    }
}