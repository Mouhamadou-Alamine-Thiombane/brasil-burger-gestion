package com.brasilburger.entity; 
 
import jakarta.persistence.*; 
import java.time.LocalDateTime; 
import java.util.ArrayList; 
import java.util.List; 
 
@Entity 
@Table(name = "clients") 
public class Client { 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
 
    @Column(nullable = false) 
    private String nom; 
 
    @Column(nullable = false) 
    private String prenom; 
 
    @Column(nullable = false, unique = true) 
    private String telephone; 
 
    @Column(unique = true) 
    private String email; 
 
    @Column(name = "mot_de_passe") 
    private String motDePasse; 
 
    private String adresse; 
 
    @Column(name = "created_at") 
    private LocalDateTime createdAt = LocalDateTime.now(); 
 
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL) 
 
    // Constructeurs 
    public Client() {} 
 
    public Client(String nom, String prenom, String telephone, String email, String motDePasse) { 
        this.nom = nom; 
        this.prenom = prenom; 
        this.telephone = telephone; 
        this.email = email; 
        this.motDePasse = motDePasse; 
    } 
 
    // Getters et Setters 
    public Long getId() { return id; } 
    public void setId(Long id) { this.id = id; } 
 
    public String getNom() { return nom; } 
    public void setNom(String nom) { this.nom = nom; } 
 
    public String getPrenom() { return prenom; } 
    public void setPrenom(String prenom) { this.prenom = prenom; } 
 
    public String getTelephone() { return telephone; } 
    public void setTelephone(String telephone) { this.telephone = telephone; } 
 
    public String getEmail() { return email; } 
    public void setEmail(String email) { this.email = email; } 
 
    public String getMotDePasse() { return motDePasse; } 
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; } 
 
    public String getAdresse() { return adresse; } 
    public void setAdresse(String adresse) { this.adresse = adresse; } 
 
    public LocalDateTime getCreatedAt() { return createdAt; } 
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; } 
 
} 
