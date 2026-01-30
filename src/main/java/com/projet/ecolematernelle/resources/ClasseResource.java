package com.projet.ecolematernelle.resources;

import com.projet.ecolematernelle.entities.Classe;
import com.projet.ecolematernelle.entities.Enseignant;
import com.projet.ecolematernelle.services.ClasseService;
import com.projet.ecolematernelle.services.EnseignantService;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * API REST pour la gestion des classes
 */
@Path("/classes")
@Produces({"application/json", "application/xml"})
@Consumes({"application/json", "application/xml"})
public class ClasseResource {
    
    @EJB
    private ClasseService classeService;
    
    @EJB
    private EnseignantService enseignantService;
    
    /**
     * GET /resources/classes - Récupérer toutes les classes
     */
    @GET
    public Response obtenirToutesLesClasses() {
        try {
            List<Classe> classes = classeService.obtenirToutesLesClasses();
            return Response.ok(classes).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la récupération des classes: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * GET /resources/classes/{id} - Récupérer une classe par ID
     */
    @GET
    @Path("{id}")
    public Response obtenirClasseParId(@PathParam("id") Long id) {
        try {
            Classe classe = classeService.obtenirClasseParId(id);
            if (classe == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Classe avec l'ID " + id + " non trouvée")
                        .build();
            }
            return Response.ok(classe).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * POST /resources/classes - Créer une nouvelle classe
     */
    @POST
    public Response creerClasse(Classe classe) {
        try {
            // Validation des paramètres obligatoires
            if (classe.getNom() == null || classe.getNom().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Le nom de la classe est obligatoire")
                        .build();
            }
            if (classe.getPromotion() == null || classe.getPromotion().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("La promotion est obligatoire")
                        .build();
            }
            if (classe.getCapacite() == null || classe.getCapacite() <= 0) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("La capacité doit être supérieure à 0")
                        .build();
            }
            if (classe.getEnseignant() == null || classe.getEnseignant().getId() == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Un enseignant doit être assigné à la classe")
                        .build();
            }
            
            // Vérifier que l'enseignant existe
            Enseignant enseignant = enseignantService.obtenirEnseignantParId(classe.getEnseignant().getId());
            if (enseignant == null) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("L'enseignant avec l'ID " + classe.getEnseignant().getId() + " n'existe pas")
                        .build();
            }
            
            classe.setEnseignant(enseignant);
            Classe classeCree = classeService.creerClasse(classe);
            return Response.status(Response.Status.CREATED)
                    .entity(classeCree)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * PUT /resources/classes/{id} - Mettre à jour une classe
     */
    @PUT
    @Path("{id}")
    public Response mettreAJourClasse(@PathParam("id") Long id, Classe classeMaj) {
        try {
            Classe classeExistante = classeService.obtenirClasseParId(id);
            if (classeExistante == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Classe avec l'ID " + id + " non trouvée")
                        .build();
            }
            
            // Vérifier l'enseignant si modifié
            if (classeMaj.getEnseignant() != null && classeMaj.getEnseignant().getId() != null) {
                Enseignant enseignant = enseignantService.obtenirEnseignantParId(classeMaj.getEnseignant().getId());
                if (enseignant == null) {
                    return Response.status(Response.Status.BAD_REQUEST)
                            .entity("L'enseignant avec l'ID " + classeMaj.getEnseignant().getId() + " n'existe pas")
                            .build();
                }
                classeMaj.setEnseignant(enseignant);
            }
            
            classeMaj.setId(id);
            Classe classeMise = classeService.mettreAJourClasse(classeMaj);
            return Response.ok(classeMise).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * DELETE /resources/classes/{id} - Supprimer une classe
     */
    @DELETE
    @Path("{id}")
    public Response supprimerClasse(@PathParam("id") Long id) {
        try {
            Classe classe = classeService.obtenirClasseParId(id);
            if (classe == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Classe avec l'ID " + id + " non trouvée")
                        .build();
            }
            
            classeService.supprimerClasse(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la suppression: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * GET /resources/classes/promotion/{promotion} - Récupérer les classes par promotion
     */
    @GET
    @Path("promotion/{promotion}")
    public Response obtenirClassesParPromotion(@PathParam("promotion") String promotion) {
        try {
            List<Classe> classes = classeService.obtenirClassesParPromotion(promotion);
            return Response.ok(classes).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la recherche: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * GET /resources/classes/enseignant/{enseignantId} - Récupérer les classes d'un enseignant
     */
    @GET
    @Path("enseignant/{enseignantId}")
    public Response obtenirClassesParEnseignant(@PathParam("enseignantId") Long enseignantId) {
        try {
            Enseignant enseignant = enseignantService.obtenirEnseignantParId(enseignantId);
            if (enseignant == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Enseignant avec l'ID " + enseignantId + " non trouvé")
                        .build();
            }
            
            List<Classe> classes = classeService.obtenirClassesParEnseignant(enseignantId);
            return Response.ok(classes).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la recherche: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * GET /resources/classes/nom/{nom} - Récupérer une classe par nom
     */
    @GET
    @Path("nom/{nom}")
    public Response obtenirClasseParNom(@PathParam("nom") String nom) {
        try {
            Classe classe = classeService.obtenirClasseParNom(nom);
            if (classe == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Classe avec le nom '" + nom + "' non trouvée")
                        .build();
            }
            return Response.ok(classe).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
}
