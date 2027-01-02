package tn.itbs.agri.donnees.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jeux_donnees")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class JeuDonnees {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Simple identifiant : le producteur vit dans une AUTRE base (service Producteurs).
    // Pas de relation JPA possible entre deux microservices.
    @Column(nullable = false)
    private Long producteurId;

    @Column(nullable = false)
    private String titre;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private String format;                 // CSV, JSON, PDF...

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategorieDonnees categorie;

    @Column(nullable = false)
    private LocalDateTime datePublication;

    // Ce que le producteur DEMANDE pour ce jeu
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Visibilite visibiliteDemandee;

    // Ce qui s'APPLIQUE reellement = min(demandee, consentement), PRIVE si non actif
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Visibilite visibiliteEffective;

    @OneToMany(mappedBy = "jeuDonnees", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Metadonnee> metadonnees = new ArrayList<>();

    public void remplacerMetadonnees(List<Metadonnee> nouvelles) {
        metadonnees.clear();
        nouvelles.forEach(m -> {
            m.setJeuDonnees(this);
            metadonnees.add(m);
        });
    }
}
