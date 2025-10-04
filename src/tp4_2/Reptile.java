package tp4_2;

public class Reptile extends Animal {
    private String ecailles;

    public Reptile(int id, String nom, int age, String ecailles) {
        super(id, nom, age);
        this.ecailles = ecailles;
    }

    public String getEcailles() { return ecailles; }

    @Override
    public String toString() {
        return super.toString() + " {Reptile, écailles=" + ecailles + "}";
    }
}