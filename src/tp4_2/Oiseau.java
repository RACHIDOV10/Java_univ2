package tp4_2;

public class Oiseau extends Animal {
    private double envergure;

    public Oiseau(int id, String nom, int age, double envergure) {
        super(id, nom, age);
        this.envergure = envergure;
    }

    public double getEnvergure() { return envergure; }

    public void voler() {
        System.out.println(getNom() + " s'envole avec une envergure de " + envergure + " m.");
    }

    @Override
    public String toString() {
        return super.toString() + " {Oiseau, envergure=" + envergure + "}";
    }
}