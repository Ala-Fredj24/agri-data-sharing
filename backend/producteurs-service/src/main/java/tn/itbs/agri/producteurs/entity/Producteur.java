package tn.itbs.agri.producteurs.entity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity                                  // « cette classe = une table en base »
@Table(name = "producteurs")             // nom de la table
@Getter @Setter                          // Lombok : génère getNom(), setNom()...
@NoArgsConstructor @AllArgsConstructor   // Lombok : constructeurs vide et complet
@Builder                                 // Lombok : Producteur.builder().nom("Ahmed").build()
public class Producteur {

    @Id                                                    // clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // auto-incrément : 1, 2, 3...
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false, unique = true)   // obligatoire et unique : pas deux comptes avec le même email
    private String email;

    private String region;

    @Enumerated(EnumType.STRING)   // stocker "ADMIN" en texte (et non 0, 1, 2) : lisible et sans piège
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutProducteur statut;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Consentement consentement;

    // Un producteur possède plusieurs exploitations
    @OneToMany(mappedBy = "producteur", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Exploitation> exploitations = new ArrayList<>();
}
