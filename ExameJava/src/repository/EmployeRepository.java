package repository;

import java.util.ArrayList;
import model.Employe;

public class EmployeRepository {

    // Stockage des employés
    private ArrayList<Employe> employes = new ArrayList<>();

    // Taille maximale
    private final int MAX = 10;

    // Ajouter un employé
    public void ajouter(Employe e) {

        if (employes.size() >= MAX) {
            System.out.println("Erreur : le tableau est plein.");
            return;
        }

        employes.add(e);
    }

    // Lister tous les employés
    public Employe[] listerTous() {

        Employe[] tableau = new Employe[employes.size()];

        for (int i = 0; i < employes.size(); i++) {
            tableau[i] = employes.get(i);
        }

        return tableau;
    }

    // Rechercher par matricule
    public Employe rechercherParMatricule(String matricule) {

        for (Employe e : employes) {

            if (e.getMatricule().equalsIgnoreCase(matricule)) {
                return e;
            }
        }

        return null;
    }

    // Compter les employés
    public int compter() {
        return employes.size();
    }
}