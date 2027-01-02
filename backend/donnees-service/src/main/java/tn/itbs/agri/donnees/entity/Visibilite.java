package tn.itbs.agri.donnees.entity;

/**
 * Les trois niveaux de visibilite, du plus restrictif au plus ouvert.
 * L'ordre de declaration compte : PRIVE (0) < PARTENAIRES (1) < PUBLIC (2).
 */
public enum Visibilite {
    PRIVE, PARTENAIRES, PUBLIC;

    /** Renvoie la plus restrictive des deux visibilites (le "minimum"). */
    public Visibilite plusRestrictive(Visibilite autre) {
        return this.ordinal() <= autre.ordinal() ? this : autre;
    }
}
