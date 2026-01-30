package com.projet.ecolematernelle.services;

import com.projet.ecolematernelle.entities.Enseignant;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

/**
 * Service métier pour la gestion des enseignants
 */
@Stateless
public class EnseignantService {
    
    @PersistenceContext(name = "my_persistence_unit")
    private EntityManager em;
    
    /**
     * Ajouter un nouvel enseignant
     */
    public Enseignant creerEnseignant(Enseignant enseignant) {
        em.persist(enseignant);
        return enseignant;
    }
    
    /**
     * Récupérer un enseignant par ID
     */
    public Enseignant obtenirEnseignantParId(Long id) {
        return em.find(Enseignant.class, id);
    }
    
    /**
     * Récupérer tous les enseignants
     */
    public List<Enseignant> obtenirTousLesEnseignants() {
        Query query = em.createQuery("SELECT e FROM Enseignant e");
        return query.getResultList();
    }
    
    /**
     * Mettre à jour les informations d'un enseignant
     */
    public Enseignant mettreAJourEnseignant(Enseignant enseignant) {
        return em.merge(enseignant);
    }
    
    /**
     * Supprimer un enseignant
     */
    public void supprimerEnseignant(Long id) {
        Enseignant enseignant = em.find(Enseignant.class, id);
        if (enseignant != null) {
            em.remove(enseignant);
        }
    }
    
    /**
     * Rechercher un enseignant par nom
     */
    public List<Enseignant> rechercherParNom(String nom) {
        Query query = em.createQuery("SELECT e FROM Enseignant e WHERE LOWER(e.nom) LIKE LOWER(:nom)");
        query.setParameter("nom", "%" + nom + "%");
        return query.getResultList();
    }
}
