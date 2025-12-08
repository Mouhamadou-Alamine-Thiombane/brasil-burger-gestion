package com.brasilburger; 
 
import com.brasilburger.entity.Burger; 
import com.brasilburger.entity.Complement; 
import com.brasilburger.entity.Menu; 
import jakarta.persistence.EntityManager; 
import java.math.BigDecimal; 
import java.util.ArrayList; 
import java.util.List; 
import java.util.Scanner; 
 
public class MenuManager { 
    private EntityManager em; 
    private Scanner scanner; 
 
    public MenuManager(EntityManager em, Scanner scanner) { 
        this.em = em; 
        this.scanner = scanner; 
    } 
 
    public void gererMenus() { 
        boolean continuer = true; 
        while (continuer) { 
            System.out.println("\n=== GESTION DES MENUS ==="); 
            System.out.println("1. Cr‚er un menu"); 
            System.out.println("2. Lister les menus"); 
            System.out.println("3. Voir les d‚tails d'un menu"); 
            System.out.println("4. Modifier un menu"); 
            System.out.println("5. Archiver un menu"); 
            System.out.println("6. Calculer le prix d'un menu"); 
            System.out.println("0. Retour au menu principal"); 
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
                    voirDetailsMenu(); 
                    break; 
                case 4: 
                    modifierMenu(); 
                    break; 
                case 5: 
                    archiverMenu(); 
                    break; 
                case 6: 
                    calculerPrixMenu(); 
                    break; 
                case 0: 
                    continuer = false; 
                    break; 
                default: 
                    System.out.println("Choix invalide !"); 
            } 
        } 
    } 
 
    private void creerMenu() { 
        System.out.println("\n=== CREATION D'UN MENU ==="); 
        System.out.print("Nom du menu: "); 
        String nom = scanner.nextLine(); 
 
        System.out.print("URL de l'image: "); 
        String imageUrl = scanner.nextLine(); 
 
        // S‚lection des burgers 
        System.out.println("\n=== SELECTION DES BURGERS ==="); 
                .getResultList(); 
 
        for (Burger burger : tousBurgers) { 
            System.out.printf("ID: %d | Nom: %s | Prix: %s%n", burger.getId(), burger.getNom(), burger.getPrix()); 
        } 
 
        System.out.print("Entrez les IDs des burgers (s‚par‚s par des virgules, 0 pour terminer): "); 
        String burgerIds = scanner.nextLine(); 
        String[] ids = burgerIds.split(","); 
 
        for (String idStr : ids) { 
            if (idStr.trim().equals("0")) break; 
            try { 
                Long id = Long.parseLong(idStr.trim()); 
                Burger burger = em.find(Burger.class, id); 
                    burgers.add(burger); 
                    System.out.println("Burger ajout‚: " + burger.getNom()); 
                } 
            } catch (NumberFormatException e) { 
                System.out.println("ID invalide: " + idStr); 
            } 
        } 
 
        // S‚lection des compl‚ments 
        System.out.println("\n=== SELECTION DES COMPLEMENTS ==="); 
                .getResultList(); 
 
        for (Complement complement : tousComplements) { 
            System.out.printf("ID: %d | Nom: %s | Prix: %s%n", complement.getId(), complement.getNom(), complement.getPrix()); 
        } 
 
        System.out.print("Entrez les IDs des compl‚ments (s‚par‚s par des virgules, 0 pour terminer): "); 
        String complementIds = scanner.nextLine(); 
        String[] cIds = complementIds.split(","); 
 
        for (String idStr : cIds) { 
            if (idStr.trim().equals("0")) break; 
            try { 
                Long id = Long.parseLong(idStr.trim()); 
                Complement complement = em.find(Complement.class, id); 
                    complements.add(complement); 
                    System.out.println("Complement ajout‚: " + complement.getNom()); 
                } 
            } catch (NumberFormatException e) { 
                System.out.println("ID invalide: " + idStr); 
            } 
        } 
 
        // Cr‚ation du menu 
        em.getTransaction().begin(); 
        Menu menu = new Menu(); 
        menu.setNom(nom); 
        menu.setImageUrl(imageUrl); 
        menu.setBurgers(burgers); 
        menu.setComplements(complements); 
        em.persist(menu); 
        em.getTransaction().commit(); 
 
        BigDecimal prixTotal = menu.getPrixTotal(); 
        System.out.println("Menu cr‚‚ avec succŠs !"); 
        System.out.println("ID: " + menu.getId()); 
        System.out.println("Prix total du menu: " + prixTotal + " FCFA"); 
    } 
 
    private void listerMenus() { 
        System.out.println("\n=== LISTE DES MENUS ==="); 
                .getResultList(); 
 
        if (menus.isEmpty()) { 
            System.out.println("Aucun menu disponible."); 
            return; 
        } 
 
        for (Menu menu : menus) { 
            BigDecimal prixTotal = menu.getPrixTotal(); 
            System.out.printf("ID: %d | Nom: %s | Prix total: %s FCFA | Burgers: %d | Compl‚ments: %d%n", 
                    menu.getId(), menu.getNom(), prixTotal, menu.getBurgers().size(), menu.getComplements().size()); 
        } 
    } 
 
    private void voirDetailsMenu() { 
        System.out.print("ID du menu: "); 
        Long id = scanner.nextLong(); 
        scanner.nextLine(); 
 
        Menu menu = em.find(Menu.class, id); 
            System.out.println("Menu non trouv‚ ou archiv‚."); 
            return; 
        } 
 
        System.out.println("\n=== DETAILS DU MENU ==="); 
        System.out.println("ID: " + menu.getId()); 
        System.out.println("Nom: " + menu.getNom()); 
        System.out.println("Image: " + menu.getImageUrl()); 
        System.out.println("Prix total: " + menu.getPrixTotal() + " FCFA"); 
 
        System.out.println("\nBurgers inclus:"); 
        for (Burger burger : menu.getBurgers()) { 
            System.out.printf("  - %s (%.2f FCFA)%n", burger.getNom(), burger.getPrix()); 
        } 
 
        System.out.println("\nCompl‚ments inclus:"); 
        for (Complement complement : menu.getComplements()) { 
            System.out.printf("  - %s (%.2f FCFA)%n", complement.getNom(), complement.getPrix()); 
        } 
    } 
 
    private void modifierMenu() { 
        System.out.print("ID du menu … modifier: "); 
        Long id = scanner.nextLong(); 
        scanner.nextLine(); 
 
        Menu menu = em.find(Menu.class, id); 
            System.out.println("Menu non trouv‚ ou archiv‚."); 
            return; 
        } 
 
        System.out.println("\nMenu actuel:"); 
        System.out.println("Nom: " + menu.getNom()); 
        System.out.println("Image: " + menu.getImageUrl()); 
 
        System.out.print("Nouveau nom (laissez vide pour ne pas changer): "); 
        String nouveauNom = scanner.nextLine(); 
        if (!nouveauNom.isEmpty()) { 
            menu.setNom(nouveauNom); 
        } 
 
        System.out.print("Nouvelle URL d'image (laissez vide pour ne pas changer): "); 
        String nouvelleImage = scanner.nextLine(); 
        if (!nouvelleImage.isEmpty()) { 
            menu.setImageUrl(nouvelleImage); 
        } 
 
        em.getTransaction().begin(); 
        em.merge(menu); 
        em.getTransaction().commit(); 
 
        System.out.println("Menu modifi‚ avec succŠs !"); 
        System.out.println("Nouveau prix total: " + menu.getPrixTotal() + " FCFA"); 
    } 
 
    private void archiverMenu() { 
        System.out.print("ID du menu … archiver: "); 
        Long id = scanner.nextLong(); 
        scanner.nextLine(); 
 
        Menu menu = em.find(Menu.class, id); 
        if (menu == null) { 
            System.out.println("Menu non trouv‚."); 
            return; 
        } 
 
        em.getTransaction().begin(); 
        menu.setEstArchive(true); 
        em.merge(menu); 
        em.getTransaction().commit(); 
 
        System.out.println("Menu archiv‚ avec succŠs !"); 
    } 
 
    private void calculerPrixMenu() { 
        System.out.print("ID du menu: "); 
        Long id = scanner.nextLong(); 
        scanner.nextLine(); 
 
        Menu menu = em.find(Menu.class, id); 
            System.out.println("Menu non trouv‚ ou archiv‚."); 
            return; 
        } 
 
        BigDecimal prixTotal = menu.getPrixTotal(); 
        System.out.println("\n=== CALCUL DU PRIX DU MENU ==="); 
        System.out.println("Menu: " + menu.getNom()); 
 
        System.out.println("\nD‚tail du calcul:"); 
        BigDecimal totalBurgers = BigDecimal.ZERO; 
        for (Burger burger : menu.getBurgers()) { 
            System.out.printf("  - %s: %.2f FCFA%n", burger.getNom(), burger.getPrix()); 
            totalBurgers = totalBurgers.add(burger.getPrix()); 
        } 
 
        BigDecimal totalComplements = BigDecimal.ZERO; 
        for (Complement complement : menu.getComplements()) { 
            System.out.printf("  - %s: %.2f FCFA%n", complement.getNom(), complement.getPrix()); 
            totalComplements = totalComplements.add(complement.getPrix()); 
        } 
 
        System.out.println("\nSous-total burgers: " + totalBurgers + " FCFA"); 
        System.out.println("Sous-total compl‚ments: " + totalComplements + " FCFA"); 
        System.out.println("TOTAL: " + prixTotal + " FCFA"); 
    } 
} 
