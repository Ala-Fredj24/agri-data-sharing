package tn.itbs.agri.donnees.dto;

import jakarta.validation.constraints.NotBlank;
import tn.itbs.agri.donnees.entity.Metadonnee;

public record MetadonneeDto(@NotBlank String cle, String valeur) {

    public static MetadonneeDto from(Metadonnee m) {
        return new MetadonneeDto(m.getCle(), m.getValeur());
    }

    public Metadonnee versEntite() {
        return Metadonnee.builder().cle(cle).valeur(valeur).build();
    }
}
