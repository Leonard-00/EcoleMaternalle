package com.projet.ecolematernelle.resources;

import com.projet.ecolematernelle.entities.Enseignant;
import com.projet.ecolematernelle.services.EnseignantService;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * API REST pour la gestion des enseignants
 */
@Path("/enseignants")
@Produces({"application/json", "application/xml"})
@Consumes({"application/json", "application/xml"})
public class EnseignantResource {
    
    @EJB
    private EnseignantService enseignantService;
    
    /**
     * GET /resources/enseignants - Récupérer tous les enseignants
     */
    @GET
    public Response obtenirTousLesEnseignants() {
        try {
            List<Enseignant> enseignants = enseignantService.obtenirTousLesEnseignants();
            return Response.ok(enseignants).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la récupération des enseignants: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * GET /resources/enseignants/{id} - Récupérer un enseignant par ID
     */
    @GET
    @Path("{id}")
    public Response obtenirEnseignantParId(@PathParam("id") Long id) {
        try {
            Enseignant enseignant = enseignantService.obtenirEnseignantParId(id);
            if (enseignant == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Enseignant avec l'ID " + id + " non trouvé")
                        .build();
            }
            return Response.ok(enseignant).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * POST /resources/enseignants - Créer un nouvel enseignant
     */
    @POST
    public Response creerEnseignant(Enseignant enseignant) {
        try {
            if (enseignant.getNom() == null || enseignant.getNom().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Le nom de l'enseignant est obligatoire")
                        .build();
            }
            if (enseignant.getPrenom() == null || enseignant.getPrenom().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Le prénom de l'enseignant est obligatoire")
                        .build();
            }
            
            Enseignant enseignantCree = enseignantService.creerEnseignant(enseignant);
            return Response.status(Response.Status.CREATED)
                    .entity(enseignantCree)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * PUT /resources/enseignants/{id} - Mettre à jour un enseignant
     */
    @PUT
    @Path("{id}")
    public Response mettreAJourEnseignant(@PathParam("id") Long id, Enseignant enseignantMaj) {
        try {
            Enseignant enseignantExistant = enseignantService.obtenirEnseignantParId(id);
            if (enseignantExistant == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Enseignant avec l'ID " + id + " non trouvé")
                        .build();
            }
            
            enseignantMaj.setId(id);
            Enseignant enseignantMis = enseignantService.mettreAJourEnseignant(enseignantMaj);
            return Response.ok(enseignantMis).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la mise à jour: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * DELETE /resources/enseignants/{id} - Supprimer un enseignant
     */
    @DELETE
    @Path("{id}")
    public Response supprimerEnseignant(@PathParam("id") Long id) {
        try {
            Enseignant enseignant = enseignantService.obtenirEnseignantParId(id);
            if (enseignant == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Enseignant avec l'ID " + id + " non trouvé")
                        .build();
            }
            
            enseignantService.supprimerEnseignant(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la suppression: " + e.getMessage())
                    .build();
        }
    }
    
    /**
     * GET /resources/enseignants/recherche/{nom} - Rechercher par nom
     */
    @GET
    @Path("recherche/{nom}")
    public Response rechercherParNom(@PathParam("nom") String nom) {
        try {
            List<Enseignant> enseignants = enseignantService.rechercherParNom(nom);
            return Response.ok(enseignants).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la recherche: " + e.getMessage())
                    .build();
        }
    }
}
