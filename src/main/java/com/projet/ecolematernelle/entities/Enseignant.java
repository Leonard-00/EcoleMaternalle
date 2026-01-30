package com.projet.ecolematernelle.entities;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 * Entité Enseignant - Représente un enseignant associé à une classe
 */
@Entity
@Table(name = "ENSEIGNANT")
public class Enseignant implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ENSEIGNANT_ID")
    private Long id;
    
    @Column(name = "NOM", nullable = false, length = 100)
    private String nom;
    
    @Column(name = "PRENOM", nullable = false, length = 100)
    private String prenom;
    
    @Column(name = "EMAIL", length = 150)
    private String email;
    
    @Column(name = "TELEPHONE", length = 20)
    private String telephone;
    
    @Column(name = "SPECIALITE", length = 100)
    private String specialite;
    
    // Constructors
    public Enseignant() {
    }
    
    public Enseignant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }
    
    public Enseignant(String nom, String prenom, String email, String telephone, String specialite) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.specialite = specialite;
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
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public String getSpecialite() {
        return specialite;
    }
    
    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
    
    @Override
    public String toString() {
        return "Enseignant{" + "id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", email=" + email + '}';
    }
}
