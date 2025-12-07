package com.brasilburger; 
 
public class Burger { 
    private int id; 
    private String nom; 
    private double prix; 
    private String imageUrl; 
    private String description; 
    private boolean archive; 
 
    public Burger(String nom, double prix, String imageUrl, String description) { 
        this.nom = nom; 
        this.prix = prix; 
        this.imageUrl = imageUrl; 
        this.description = description; 
        this.archive = false; 
    } 
 
    // Getters 
    public int getId() { return id; } 
    public String getNom() { return nom; } 
    public double getPrix() { return prix; } 
    public String getImageUrl() { return imageUrl; } 
    public String getDescription() { return description; } 
    public boolean isArchive() { return archive; } 
 
    // Setters 
    public void setId(int id) { this.id = id; } 
    public void setNom(String nom) { this.nom = nom; } 
    public void setPrix(double prix) { this.prix = prix; } 
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; } 
    public void setDescription(String description) { this.description = description; } 
    public void setArchive(boolean archive) { this.archive = archive; } 
 
    @Override 
    public String toString() { 
        return String.format("%s (%.2f FCFA) - %s", nom, prix, description); 
    } 
} 
