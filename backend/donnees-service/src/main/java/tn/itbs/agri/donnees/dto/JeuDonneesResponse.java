package tn.itbs.agri.donnees.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import tn.itbs.agri.donnees.entity.CategorieDonnees;
import tn.itbs.agri.donnees.entity.JeuDonnees;
import tn.itbs.agri.donnees.entity.Visibilite;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)   // n'affiche pas "avertissement" s'il est vide
public record JeuDonneesResponse(
        Long id,
        Long producteurId,
        String titre,
        String description,
        String format,
        CategorieDonnees categorie,
        LocalDateTime datePublication,
        Visibilite visibiliteDemandee,
        Visibilite visibiliteEffective,
        List<MetadonneeDto> metadonnees,
        String avertissement
) {
    public static JeuDonneesResponse from(JeuDonnees j) {
        return from(j, null);
    }

    public static JeuDonneesResponse from(JeuDonnees j, String avertissement) {
        return new JeuDonneesResponse(j.getId(), j.getProducteurId(), j.getTitre(), j.getDescription(),
                j.getFormat(), j.getCategorie(), j.getDatePublication(), j.getVisibiliteDemandee(),
                j.getVisibiliteEffective(), j.getMetadonnees().stream().map(MetadonneeDto::from).toList(),
                avertissement);
    }
}
