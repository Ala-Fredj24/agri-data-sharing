package tn.itbs.agri.donnees.client;

/**
 * Reponse du service Producteurs a la question "a-t-il le droit ?".
 * Les valeurs sont gardees en texte : DonneesPartagees ne depend pas des classes de Producteurs.
 */
public record AutorisationProducteur(
        Long producteurId,
        String role,
        String statut,
        String consentement
) {
    public static final String STATUT_INCONNU = "INCONNU";

    /** Reponse de secours (fallback) : on ne sait rien, donc on suppose le pire. */
    public static AutorisationProducteur indisponible(Long producteurId) {
        return new AutorisationProducteur(producteurId, null, STATUT_INCONNU, "AUCUN");
    }

    /** false quand Producteurs n'a pas pu repondre et que le fallback a ete utilise. */
    public boolean disponible() {
        return !STATUT_INCONNU.equals(statut);
    }

    public boolean actif() {
        return "ACTIF".equals(statut);
    }
}
