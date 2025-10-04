package tp4_2;

public class Animal {
    private int id;
    private String nom;
    private int age;

    public Animal(int id, String nom, int age) {
        this.id = id;
        this.nom = nom;
        this.age = age;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return "Animal[id=" + id + ", nom=" + nom + ", age=" + age + "]";
    }
}