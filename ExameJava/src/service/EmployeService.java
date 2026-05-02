package service;

import model.Employe;
import repository.EmployeRepository;

public class EmployeService {

    private EmployeRepository repository;

    // Constructeur
    public EmployeService() {
        repository = new EmployeRepository();
    }

    // Inscription d'un employé
    public void inscrireEmploye(String matricule,
                                String nom,
                                String prenom,
                                String departement,
                                double salaireBrut) {

        // Validation matricule
        if (matricule == null || matricule.isEmpty()) {
            System.out.println("Erreur : matricule obligatoire.");
            return;
        }

        // Vérification doublon
        if (repository.rechercherParMatricule(matricule) != null) {
            System.out.println("Erreur : matricule déjà existant.");
            return;
        }

        // Validation nom
        if (nom == null || nom.isEmpty()) {
            System.out.println("Erreur : nom obligatoire.");
            return;
        }

        // Validation prénom
        if (prenom == null || prenom.isEmpty()) {
            System.out.println("Erreur : prénom obligatoire.");
            return;
        }

        // Validation salaire
        if (salaireBrut <= 0) {
            System.out.println("Erreur : salaire invalide.");
            return;
        }

        // Création employé
        Employe employe = new Employe(
                matricule,
                nom,
                prenom,
                departement,
                salaireBrut
        );

        // Enregistrement
        repository.ajouter(employe);

        System.out.println(" Employé enregistré avec succès.");
    }

    // Afficher tous les employés
    public void afficherTousLesEmployes() {

        Employe[] employes = repository.listerTous();

        if (employes.length == 0) {
            System.out.println("Aucun employé enregistré.");
            return;
        }

        for (Employe e : employes) {
            e.afficher();
        }
    }

    // Rechercher et afficher
    public void rechercherEtAfficher(String matricule) {

        Employe e = repository.rechercherParMatricule(matricule);

        if (e == null) {
            System.out.println("Employé introuvable.");
        } else {
            e.afficher();
        }
    }

    // Afficher statistiques
    public void afficherStatistiques() {

        Employe[] employes = repository.listerTous();

        int nombre = repository.compter();

        if (nombre == 0) {
            System.out.println("Aucune statistique disponible.");
            return;
        }

        double sommeBrut = 0;
        double sommeNet = 0;

        for (Employe e : employes) {

            sommeBrut += e.getSalaireBrut();
            sommeNet += e.calculerSalaireNet();
        }

        double moyenneBrut = sommeBrut / nombre;
        double moyenneNet = sommeNet / nombre;

        System.out.println("===== STATISTIQUES =====");
        System.out.println("Nombre employés : " + nombre);
        System.out.println("Salaire brut moyen : " + moyenneBrut + " F");
        System.out.println("Salaire net moyen  : " + moyenneNet + " F");
        System.out.println("========================");
    }
}