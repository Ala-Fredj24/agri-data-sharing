package tn.itbs.agri.producteurs.dto;

import tn.itbs.agri.producteurs.entity.Consentement;
import tn.itbs.agri.producteurs.entity.Producteur;
import tn.itbs.agri.producteurs.entity.Role;
import tn.itbs.agri.producteurs.entity.StatutProducteur;

/**
 * Reponse "a-t-il le droit ?" destinee aux autres microservices (appel OpenFeign).
 * On n'expose que ce qui est utile a la decision : pas de nom, pas d'email.
 */
public record AutorisationResponse(
        Long producteurId,
        Role role,
        StatutProducteur statut,
        Consentement consentement
) {
    public static AutorisationResponse from(Producteur p) {
        return new AutorisationResponse(p.getId(), p.getRole(), p.getStatut(), p.getConsentement());
    }
}
