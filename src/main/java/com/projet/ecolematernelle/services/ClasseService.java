package com.projet.ecolematernelle.services;

import com.projet.ecolematernelle.entities.Classe;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

/**
 * Service métier pour la gestion des classes
 */
@Stateless
public class ClasseService {
    
    @PersistenceContext(name = "my_persistence_unit")
    private EntityManager em;
    
    /**
     * Créer une nouvelle classe
     */
    public Classe creerClasse(Classe classe) {
        em.persist(classe);
        return classe;
    }
    
    /**
     * Récupérer une classe par ID
     */
    public Classe obtenirClasseParId(Long id) {
        return em.find(Classe.class, id);
    }
    
    /**
     * Récupérer toutes les classes
     */
    public List<Classe> obtenirToutesLesClasses() {
        Query query = em.createQuery("SELECT c FROM Classe c ORDER BY c.nom");
        return query.getResultList();
    }
    
    /**
     * Récupérer les classes par promotion
     */
    public List<Classe> obtenirClassesParPromotion(String promotion) {
        Query query = em.createQuery("SELECT c FROM Classe c WHERE c.promotion = :promotion ORDER BY c.nom");
        query.setParameter("promotion", promotion);
        return query.getResultList();
    }
    
    /**
     * Récupérer les classes par enseignant
     */
    public List<Classe> obtenirClassesParEnseignant(Long enseignantId) {
        Query query = em.createQuery("SELECT c FROM Classe c WHERE c.enseignant.id = :enseignantId");
        query.setParameter("enseignantId", enseignantId);
        return query.getResultList();
    }
    
    /**
     * Mettre à jour les informations d'une classe
     */
    public Classe mettreAJourClasse(Classe classe) {
        return em.merge(classe);
    }
    
    /**
     * Supprimer une classe
     */
    public void supprimerClasse(Long id) {
        Classe classe = em.find(Classe.class, id);
        if (classe != null) {
            em.remove(classe);
        }
    }
    
    /**
     * Rechercher une classe par nom
     */
    public Classe obtenirClasseParNom(String nom) {
        Query query = em.createQuery("SELECT c FROM Classe c WHERE c.nom = :nom");
        query.setParameter("nom", nom);
        List<Classe> resultats = query.getResultList();
        return resultats.isEmpty() ? null : resultats.get(0);
    }
    
    /**
     * Vérifier la capacité disponible d'une classe
     */
    public boolean verifierCapaciteDisponible(Long classeId, int nombreEnfantsAjoutes) {
        Classe classe = obtenirClasseParId(classeId);
        if (classe == null) {
            return false;
        }
        // Nombre actuel serait récupéré depuis le service des enfants
        // Pour l'instant, on suppose que la vérification sera faite au niveau du service enfant
        return true;
    }
}
