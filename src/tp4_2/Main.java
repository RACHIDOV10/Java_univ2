package tp4_2;
public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Safari");

        Mamnifere m1 = new Mamnifere(1, "Lion", 5, "Dorée");
        Oiseau o1 = new Oiseau(2, "Aigle", 3, 2.3);
        Reptile r1 = new Reptile(3, "Crocodile", 12, "Épaisse");
        Mamnifere m2 = new Mamnifere(4, "Girafe", 7, "Tachetée");
        Oiseau o2 = new Oiseau(5, "Perroquet", 2, 0.4);
        Reptile r2 = new Reptile(6, "Serpent", 4, "Lisse");

        zoo.ajouterAnimal(m1);
        zoo.ajouterAnimal(o1);
        zoo.ajouterAnimal(r1);
        zoo.ajouterAnimal(m2);
        zoo.ajouterAnimal(o2);
        zoo.ajouterAnimal(r2);

        zoo.afficherAnimaux();

        Mamnifere elephant = new Mamnifere(7, "Éléphant", 15, "Grise");
        elephant.allaiter();

        Oiseau autruche = new Oiseau(8, "Autruche", 6, 1.8);
        autruche.voler();
    }
}