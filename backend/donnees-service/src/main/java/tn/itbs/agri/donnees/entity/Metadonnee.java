package tn.itbs.agri.donnees.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "metadonnees")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Metadonnee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Meme microservice : la relation JPA est permise (colonne jeu_donnees_id)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jeu_donnees_id", nullable = false)
    private JeuDonnees jeuDonnees;

    @Column(nullable = false)
    private String cle;                    // ex. variete, campagne, gouvernorat, acidite

    private String valeur;                 // ex. CHEMLALI, 2026/2027, Sfax, 0.6
}
