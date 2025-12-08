package com.brasilburger.entity; 
 
import jakarta.persistence.*; 
import java.math.BigDecimal; 
import java.time.LocalDateTime; 
import java.util.ArrayList; 
import java.util.List; 
 
@Entity 
@Table(name = "commandes") 
public class Commande { 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
 
    @ManyToOne 
    @JoinColumn(name = "client_id", nullable = false) 
    private Client client; 
 
    @Column(name = "date_commande") 
    private LocalDateTime dateCommande = LocalDateTime.now(); 
 
    @Enumerated(EnumType.STRING) 
    @Column(name = "type_commande") 
    private TypeCommande typeCommande; 
 
    @Enumerated(EnumType.STRING) 
    private StatutCommande statut = StatutCommande.EN_ATTENTE; 
 
    @Column(name = "montant_total", precision = 10, scale = 2) 
    private BigDecimal montantTotal = BigDecimal.ZERO; 
 
    @ManyToMany 
    @JoinTable( 
        name = "commande_burgers", 
        joinColumns = @JoinColumn(name = "commande_id"), 
        inverseJoinColumns = @JoinColumn(name = "burger_id") 
    ) 
 
    @ManyToMany 
    @JoinTable( 
        name = "commande_menus", 
        joinColumns = @JoinColumn(name = "commande_id"), 
        inverseJoinColumns = @JoinColumn(name = "menu_id") 
    ) 
 
    @ManyToMany 
    @JoinTable( 
        name = "commande_complements", 
        joinColumns = @JoinColumn(name = "commande_id"), 
        inverseJoinColumns = @JoinColumn(name = "complement_id") 
    ) 
 
    // M‚thode pour calculer le montant total 
    public BigDecimal calculerMontantTotal() { 
        BigDecimal total = BigDecimal.ZERO; 
 
        // Ajouter le prix des burgers 
        for (Burger burger : burgers) { 
            total = total.add(burger.getPrix()); 
        } 
 
        // Ajouter le prix des menus 
        for (Menu menu : menus) { 
            total = total.add(menu.getPrixTotal()); 
        } 
 
        // Ajouter le prix des compl‚ments 
        for (Complement complement : complements) { 
            total = total.add(complement.getPrix()); 
        } 
 
        this.montantTotal = total; 
        return total; 
    } 
 
    // Getters et Setters 
    public Long getId() { return id; } 
    public void setId(Long id) { this.id = id; } 
 
    public Client getClient() { return client; } 
    public void setClient(Client client) { this.client = client; } 
 
    public LocalDateTime getDateCommande() { return dateCommande; } 
    public void setDateCommande(LocalDateTime dateCommande) { this.dateCommande = dateCommande; } 
 
    public TypeCommande getTypeCommande() { return typeCommande; } 
    public void setTypeCommande(TypeCommande typeCommande) { this.typeCommande = typeCommande; } 
 
    public StatutCommande getStatut() { return statut; } 
    public void setStatut(StatutCommande statut) { this.statut = statut; } 
 
    public BigDecimal getMontantTotal() { return montantTotal; } 
    public void setMontantTotal(BigDecimal montantTotal) { this.montantTotal = montantTotal; } 
 
 
 
} 
