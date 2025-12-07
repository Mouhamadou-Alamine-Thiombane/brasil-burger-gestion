import java.util.Scanner; 
import java.util.ArrayList; 
import java.util.List; 
 
public class BrasiBurger { 
    public static void main(String[] args) { 
        System.out.println("=== BRASIL BURGER ==="); 
        System.out.println("1. Ajouter un burger"); 
        System.out.println("2. Voir le catalogue"); 
        System.out.print("Choix: "); 
 
        Scanner scanner = new Scanner(System.in); 
        int choix = scanner.nextInt(); 
 
        if (choix == 1) { 
            System.out.println("Fonctionnalit‚ … impl‚menter"); 
        } else if (choix == 2) { 
            System.out.println("Catalogue:"); 
            System.out.println("- Classic Burger (2500 FCFA)"); 
            System.out.println("- Cheese Burger (2800 FCFA)"); 
            System.out.println("- Frites (1000 FCFA)"); 
        } 
        scanner.close(); 
    } 
} 
