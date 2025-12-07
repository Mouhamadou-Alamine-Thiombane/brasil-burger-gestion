package com.brasilburger; 
 
import java.util.ArrayList; 
import java.util.List; 
 
public class Menu { 
    private String nom; 
    private String imageUrl; 
    private boolean archive; 
 
    public Menu() { 
        this.archive = false; 
    } 
 
    public Menu(String nom, String imageUrl) { 
        this(); 
        this.nom = nom; 
        this.imageUrl = imageUrl; 
    } 
 
    public double getPrixTotal() { 
        double total = 0; 
        for (Burger burger : burgers) { 
            total += burger.getPrix(); 
        } 
        for (Complement complement : complements) { 
            total += complement.getPrix(); 
        } 
        return total; 
    } 
 
    // Getters et Setters 
    public String getNom() { return nom; } 
    public void setNom(String nom) { this.nom = nom; } 
 
    public String getImageUrl() { return imageUrl; } 
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; } 
 
 
 
    public boolean isArchive() { return archive; } 
    public void setArchive(boolean archive) { this.archive = archive; } 
} 
