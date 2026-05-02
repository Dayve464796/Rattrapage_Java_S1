package presentation;

import java.util.Scanner;
import service.EmployeService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        EmployeService service = new EmployeService();

        int choix;

        do {

            System.out.println("===== GESTION DES EMPLOYÉS =====");
            System.out.println("1. Ajouter un employé");
            System.out.println("2. Afficher tous les employés");
            System.out.println("3. Rechercher un employé");
            System.out.println("4. Afficher les statistiques");
            System.out.println("5. Quitter");
            System.out.println("================================");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

        } while (choix != 5);
    }
}