package com.brasilburger; 
 
public class Complement { 
    private String nom; 
    private double prix; 
    private String imageUrl; 
    private boolean archive; 
 
    public Complement(String nom, double prix, String imageUrl) { 
        this.nom = nom; 
        this.prix = prix; 
        this.imageUrl = imageUrl; 
        this.archive = false; 
    } 
 
    // Getters 
    public String getNom() { return nom; } 
    public double getPrix() { return prix; } 
    public String getImageUrl() { return imageUrl; } 
    public boolean isArchive() { return archive; } 
 
    // Setters 
    public void setNom(String nom) { this.nom = nom; } 
    public void setPrix(double prix) { this.prix = prix; } 
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; } 
    public void setArchive(boolean archive) { this.archive = archive; } 
} 
