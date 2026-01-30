package com.projet.ecolematernelle.entities;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 * Entité Classe - Représente une classe de l'école maternelle
 */
@Entity
@Table(name = "CLASSE")
public class Classe implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CLASSE_ID")
    private Long id;
    
    @Column(name = "NOM", nullable = false, length = 100, unique = true)
    private String nom;
    
    @Column(name = "PROMOTION", nullable = false, length = 50)
    private String promotion;
    
    @Column(name = "CAPACITE", nullable = false)
    private Integer capacite;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ENSEIGNANT_ID", nullable = false)
    private Enseignant enseignant;
    
    @Column(name = "DESCRIPTION", length = 500)
    private String description;
    
    // Constructors
    public Classe() {
    }
    
    public Classe(String nom, String promotion, Integer capacite) {
        this.nom = nom;
        this.promotion = promotion;
        this.capacite = capacite;
    }
    
    public Classe(String nom, String promotion, Integer capacite, Enseignant enseignant) {
        this.nom = nom;
        this.promotion = promotion;
        this.capacite = capacite;
        this.enseignant = enseignant;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPromotion() {
        return promotion;
    }
    
    public void setPromotion(String promotion) {
        this.promotion = promotion;
    }
    
    public Integer getCapacite() {
        return capacite;
    }
    
    public void setCapacite(Integer capacite) {
        this.capacite = capacite;
    }
    
    public Enseignant getEnseignant() {
        return enseignant;
    }
    
    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    @Override
    public String toString() {
        return "Classe{" + "id=" + id + ", nom=" + nom + ", promotion=" + promotion + 
               ", capacite=" + capacite + ", enseignant=" + enseignant.getNom() + '}';
    }
}
