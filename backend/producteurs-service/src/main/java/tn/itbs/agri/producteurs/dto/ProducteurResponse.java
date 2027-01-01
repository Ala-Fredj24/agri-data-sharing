package tn.itbs.agri.producteurs.dto;

import tn.itbs.agri.producteurs.entity.Consentement;
import tn.itbs.agri.producteurs.entity.Producteur;
import tn.itbs.agri.producteurs.entity.Role;
import tn.itbs.agri.producteurs.entity.StatutProducteur;

public record ProducteurResponse(
        Long id,
        String nom,
        String email,
        String region,
        Role role,
        StatutProducteur statut,
        Consentement consentement
) {
    public static ProducteurResponse from(Producteur p) {
        return new ProducteurResponse(p.getId(), p.getNom(), p.getEmail(), p.getRegion(),
                p.getRole(), p.getStatut(), p.getConsentement());
    }
}
