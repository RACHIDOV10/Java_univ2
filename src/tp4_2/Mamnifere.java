package tp4_2;

public class Mamnifere extends Animal {
    private String fourrure;

    public Mamnifere(int id, String nom, int age, String fourrure) {
        super(id, nom, age);
        this.fourrure = fourrure;
    }

    public String getFourrure() { return fourrure; }

    public void allaiter() {
        System.out.println(getNom() + " allaite ses petits.");
    }

    @Override
    public String toString() {
        return super.toString() + " {Mammifere, fourrure=" + fourrure + "}";
    }
}