package tn.itbs.agri.donnees.service;

import org.springframework.stereotype.Component;
import tn.itbs.agri.donnees.client.AutorisationProducteur;
import tn.itbs.agri.donnees.entity.Visibilite;

/**
 * Le mecanisme principal du sujet : visibilite a trois niveaux liee au consentement.
 *
 *   Si le producteur n'est pas ACTIF (ou si on ne peut pas le verifier) -> PRIVE
 *   Sinon -> la plus restrictive entre la visibilite demandee et le consentement
 */
@Component
public class PolitiqueVisibilite {

    public Visibilite calculer(Visibilite demandee, AutorisationProducteur autorisation) {
        if (!autorisation.disponible() || !autorisation.actif()) {
            return Visibilite.PRIVE;
        }
        return demandee.plusRestrictive(plafond(autorisation.consentement()));
    }

    /** Le consentement global du producteur fixe le plafond de visibilite. */
    Visibilite plafond(String consentement) {
        if (consentement == null) {
            return Visibilite.PRIVE;
        }
        return switch (consentement) {
            case "PUBLIC" -> Visibilite.PUBLIC;
            case "PARTENAIRES" -> Visibilite.PARTENAIRES;
            default -> Visibilite.PRIVE;   // AUCUN ou valeur inconnue
        };
    }

    /** Un lecteur peut voir les jeux "PARTENAIRES" s'il est actif et partenaire (ou admin). */
    public boolean peutLireDonneesPartenaires(AutorisationProducteur lecteur) {
        return lecteur.disponible() && lecteur.actif()
                && ("PARTENAIRE".equals(lecteur.role()) || "ADMIN".equals(lecteur.role()));
    }
}
