package tp5_3;

import java.util.List;
import tp5_3.bean.Developpeur;
public class Utils {
   
    public static void listerPersonnes(List<? extends Personne> personnes) {
        for (Personne p : personnes) {
            p.affiche();
        }
    }

   
    public static void ajouterDeveloppeur(List<? super Developpeur> liste, Developpeur dev) {
        liste.add(dev);
    }
}
