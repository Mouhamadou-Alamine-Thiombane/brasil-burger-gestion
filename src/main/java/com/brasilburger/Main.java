package com.brasilburger; 
 
import java.util.Scanner; 
import java.util.ArrayList; 
import java.util.List; 
 
public class Main { 
    private static Scanner scanner = new Scanner(System.in); 
 
    public static void main(String[] args) { 
        System.out.println("=========================================="); 
        System.out.println("    SYSTEME DE GESTION BRASIL BURGER     "); 
        System.out.println("=========================================="); 
 
        // Donn‚es de test 
        initialiserDonneesTest(); 
 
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
                    gererMenus(); 
                    break; 
                case 3: 
                    gererComplements(); 
                    break; 
                case 4: 
                    voirCatalogue(); 
                    break; 
                case 0: 
                    running = false; 
                    System.out.println("Au revoir !"); 
                    break; 
                default: 
                    System.out.println("Choix invalide !"); 
            } 
        } 
        scanner.close(); 
    } 
 
    private static void afficherMenuPrincipal() { 
        System.out.println("\n=== MENU PRINCIPAL ==="); 
        System.out.println("1. G‚rer les Burgers"); 
        System.out.println("2. G‚rer les Menus"); 
        System.out.println("3. G‚rer les Compl‚ments"); 
        System.out.println("4. Voir le catalogue"); 
        System.out.println("0. Quitter"); 
        System.out.print("Votre choix: "); 
    } 
 
    private static void initialiserDonneesTest() { 
        // Ajouter quelques burgers de test 
        burgers.add(new Burger("Classic Burger", 2500.0, "burger1.jpg", "Burger classique")); 
        burgers.add(new Burger("Cheese Burger", 2800.0, "burger2.jpg", "Avec double fromage")); 
        burgers.add(new Burger("Bacon Burger", 3200.0, "burger3.jpg", "Avec bacon croustillant")); 
 
        // Ajouter quelques compl‚ments de test 
        complements.add(new Complement("Frites", 1000.0, "frites.jpg")); 
        complements.add(new Complement("Coca-Cola", 800.0, "coca.jpg")); 
        complements.add(new Complement("Salade C‚sar", 1500.0, "salade.jpg")); 
 
        System.out.println("Donn‚es de test initialis‚es !"); 
    } 
 
    private static void gererBurgers() { 
        System.out.println("\n=== GESTION DES BURGERS ==="); 
        System.out.println("1. Ajouter un burger"); 
        System.out.println("2. Lister les burgers"); 
        System.out.println("3. Modifier un burger"); 
        System.out.println("4. Archiver un burger"); 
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
                modifierBurger(); 
                break; 
            case 4: 
                archiverBurger(); 
                break; 
        } 
    } 
 
    private static void ajouterBurger() { 
        System.out.print("Nom du burger: "); 
        String nom = scanner.nextLine(); 
 
        System.out.print("Prix: "); 
        double prix = scanner.nextDouble(); 
        scanner.nextLine(); 
 
        System.out.print("URL de l'image: "); 
        String imageUrl = scanner.nextLine(); 
 
        System.out.print("Description: "); 
        String description = scanner.nextLine(); 
 
        Burger burger = new Burger(nom, prix, imageUrl, description); 
        burgers.add(burger); 
        System.out.println("Burger ajout‚ avec succŠs !"); 
    } 
 
    private static void listerBurgers() { 
        System.out.println("\n=== LISTE DES BURGERS ==="); 
            Burger burger = burgers.get(i); 
            if (!burger.isArchive()) { 
                System.out.printf("%d. %s - %.2f FCFA - %s%n", 
                        i + 1, burger.getNom(), burger.getPrix(), burger.getDescription()); 
            } 
        } 
    } 
 
    private static void voirCatalogue() { 
        System.out.println("\n=== CATALOGUE BRASIL BURGER ==="); 
 
        System.out.println("--- BURGERS ---"); 
        for (Burger burger : burgers) { 
            if (!burger.isArchive()) { 
                System.out.printf("- %s (%.2f FCFA)%n", burger.getNom(), burger.getPrix()); 
            } 
        } 
 
        System.out.println("\n--- COMPLEMENTS ---"); 
        for (Complement complement : complements) { 
            if (!complement.isArchive()) { 
                System.out.printf("- %s (%.2f FCFA)%n", complement.getNom(), complement.getPrix()); 
            } 
        } 
    } 
 
    // M‚thodes … impl‚menter 
    private static void modifierBurger() { 
        System.out.println("Fonctionnalit‚ … impl‚menter..."); 
    } 
 
    private static void archiverBurger() { 
        System.out.println("Fonctionnalit‚ … impl‚menter..."); 
    } 
 
    private static void gererMenus() { 
        System.out.println("\n=== GESTION DES MENUS ==="); 
        System.out.println("1. Cr‚er un menu"); 
        System.out.println("2. Lister les menus"); 
        System.out.println("3. Calculer le prix d'un menu"); 
        System.out.print("Votre choix: "); 
 
        int choix = scanner.nextInt(); 
        scanner.nextLine(); 
 
        switch (choix) { 
            case 1: 
                creerMenu(); 
                break; 
            case 2: 
                listerMenus(); 
                break; 
            case 3: 
                calculerPrixMenu(); 
                break; 
        } 
    } 
 
    private static void creerMenu() { 
        System.out.println("Fonctionnalit‚ … impl‚menter..."); 
    } 
 
    private static void listerMenus() { 
        System.out.println("Fonctionnalit‚ … impl‚menter..."); 
    } 
 
    private static void calculerPrixMenu() { 
        System.out.println("Fonctionnalit‚ … impl‚menter..."); 
    } 
 
    private static void gererComplements() { 
        System.out.println("\n=== GESTION DES COMPLEMENTS ==="); 
        System.out.println("1. Ajouter un compl‚ment"); 
        System.out.println("2. Lister les compl‚ments"); 
        System.out.println("3. Modifier un compl‚ment"); 
        System.out.print("Votre choix: "); 
 
        int choix = scanner.nextInt(); 
        scanner.nextLine(); 
 
        switch (choix) { 
            case 1: 
                ajouterComplement(); 
                break; 
            case 2: 
                listerComplements(); 
                break; 
            case 3: 
                modifierComplement(); 
                break; 
        } 
    } 
 
    private static void ajouterComplement() { 
        System.out.print("Nom du compl‚ment: "); 
        String nom = scanner.nextLine(); 
 
        System.out.print("Prix: "); 
        double prix = scanner.nextDouble(); 
        scanner.nextLine(); 
 
        System.out.print("URL de l'image: "); 
        String imageUrl = scanner.nextLine(); 
 
        Complement complement = new Complement(nom, prix, imageUrl); 
        complements.add(complement); 
        System.out.println("Compl‚ment ajout‚ avec succŠs !"); 
    } 
 
    private static void listerComplements() { 
        System.out.println("\n=== LISTE DES COMPLEMENTS ==="); 
            Complement complement = complements.get(i); 
            if (!complement.isArchive()) { 
                System.out.printf("%d. %s - %.2f FCFA%n", 
                        i + 1, complement.getNom(), complement.getPrix()); 
            } 
        } 
    } 
 
    private static void modifierComplement() { 
        System.out.println("Fonctionnalit‚ … impl‚menter..."); 
    } 
} 
