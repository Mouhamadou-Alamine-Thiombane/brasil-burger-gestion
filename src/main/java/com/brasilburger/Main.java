package com.brasilburger;

import java.util.Scanner;
import java.util.List;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    SYSTEME DE GESTION BRASIL BURGER     ");
        System.out.println("==========================================");

        try {
            // Tester la connexion a la base de donnees
            DatabaseConnection.getConnection();
            System.out.println("Connexion a la base de donnees etablie !");

            // Menu principal
            boolean running = true;
            while (running) {
                afficherMenuPrincipal();
                int choix = scanner.nextInt();
                scanner.nextLine(); // consommer la nouvelle ligne

                switch (choix) {
                    case 1:
                        gererBurgers();
                        break;
                    case 2:
                        gererComplements();
                        break;
                    case 3:
                        voirCatalogue();
                        break;
                    case 4:
                        voirStatistiques();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Au revoir !");
                        break;
                    default:
                        System.out.println("Choix invalide !");
                }
            }

        } catch (Exception e) {
            System.err.println("Erreur de connexion a la base de donnees: " + e.getMessage());
            System.out.println("Verifiez que:");
            System.out.println("1. PostgreSQL est lance");
            System.out.println("2. La base 'brasil_burger' existe");
            System.out.println("3. Le mot de passe dans DatabaseConnection.java est correct");
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    private static void afficherMenuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Gerer les Burgers");
        System.out.println("2. Gerer les Complements");
        System.out.println("3. Voir le catalogue");
        System.out.println("4. Voir les statistiques");
        System.out.println("0. Quitter");
        System.out.print("Votre choix: ");
    }

    private static void gererBurgers() {
        System.out.println("\n=== GESTION DES BURGERS ===");
        System.out.println("1. Ajouter un burger");
        System.out.println("2. Lister les burgers");
        System.out.println("3. Archiver un burger");
        System.out.print("Votre choix: ");

        int choix = scanner.nextInt();
        scanner.nextLine();

        switch (choix) {
            case 1:
                ajouterBurger();
                break;
            case 2:
                listerBurgers();
                break;
            case 3:
                archiverBurger();
                break;
        }
    }

    private static void ajouterBurger() {
        System.out.println("\n=== AJOUT D'UN BURGER ===");
        System.out.print("Nom du burger: ");
        String nom = scanner.nextLine();

        System.out.print("Prix (FCFA): ");
        double prix = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("URL de l'image (optionnel): ");
        String imageUrl = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        Burger burger = new Burger(nom, prix, imageUrl, description);
        BurgerDAO.ajouterBurger(burger);

        System.out.println("Burger ajoute avec succes ! ID: " + burger.getId());
    }

    private static void listerBurgers() {
        System.out.println("\n=== LISTE DES BURGERS ===");
        List<Burger> burgers = BurgerDAO.getAllBurgers();

        if (burgers.isEmpty()) {
            System.out.println("Aucun burger disponible.");
            return;
        }

        for (int i = 0; i < burgers.size(); i++) {
            Burger burger = burgers.get(i);
            System.out.printf("%d. ID: %d - %s%n", i + 1, burger.getId(), burger.toString());
        }
    }

    private static void archiverBurger() {
        System.out.print("\nID du burger a archiver: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        BurgerDAO.archiverBurger(id);
        System.out.println("Burger archive avec succes !");
    }

    private static void gererComplements() {
        System.out.println("\nFonctionnalite a implementer...");
    }

    private static void voirCatalogue() {
        System.out.println("\n=== CATALOGUE BRASIL BURGER ===");

        List<Burger> burgers = BurgerDAO.getAllBurgers();

        System.out.println("\n--- BURGERS DISPONIBLES ---");
        if (burgers.isEmpty()) {
            System.out.println("Aucun burger disponible.");
        } else {
            for (Burger burger : burgers) {
                System.out.println("- " + burger.toString());
            }
        }
    }

    private static void voirStatistiques() {
        System.out.println("\n=== STATISTIQUES ===");

        int nombreBurgers = BurgerDAO.countBurgers();
        System.out.println("Nombre de burgers disponibles: " + nombreBurgers);
    }
}