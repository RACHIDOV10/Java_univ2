package tp6.s;

import tp6.Employe;
import tp6.s.EmployeSalarie;

public class EmployeSalarie extends Employe {
    protected double salaireMensuel;

    public EmployeSalarie(String nom, String prenom, double salaireMensuel) {
        super(nom, prenom);
        this.salaireMensuel = salaireMensuel;
    }

    @Override
    public double calculerSalaire() {
        return salaireMensuel;
    }
}