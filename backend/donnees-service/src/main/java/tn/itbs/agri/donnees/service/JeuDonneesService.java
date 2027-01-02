package tn.itbs.agri.donnees.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.itbs.agri.donnees.client.AutorisationProducteur;
import tn.itbs.agri.donnees.dto.JeuDonneesRequest;
import tn.itbs.agri.donnees.dto.JeuDonneesResponse;
import tn.itbs.agri.donnees.dto.MetadonneeDto;
import tn.itbs.agri.donnees.entity.JeuDonnees;
import tn.itbs.agri.donnees.entity.Visibilite;
import tn.itbs.agri.donnees.exception.AccesRefuseException;
import tn.itbs.agri.donnees.exception.RessourceIntrouvableException;
import tn.itbs.agri.donnees.repository.JeuDonneesRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class JeuDonneesService {

    static final String AVERTISSEMENT_RESTRICTIF =
            "Service Producteurs indisponible : politique la plus restrictive appliquee (PRIVE)";

    private final JeuDonneesRepository jeuDonneesRepository;
    private final AutorisationService autorisationService;
    private final PolitiqueVisibilite politiqueVisibilite;

    // ---------- Gestion (producteur proprietaire) ----------

    public JeuDonneesResponse creer(JeuDonneesRequest req) {
        AutorisationProducteur autorisation = autorisationService.verifier(req.producteurId());  // appel Feign
        JeuDonnees jeu = JeuDonnees.builder()
                .producteurId(req.producteurId())
                .datePublication(LocalDateTime.now())
                .build();
        appliquer(jeu, req, autorisation);
        return JeuDonneesResponse.from(jeuDonneesRepository.save(jeu), avertissement(autorisation));
    }

    public JeuDonneesResponse modifier(Long id, JeuDonneesRequest req) {
        JeuDonnees jeu = charger(id);
        AutorisationProducteur autorisation = autorisationService.verifier(jeu.getProducteurId());
        appliquer(jeu, req, autorisation);
        return JeuDonneesResponse.from(jeu, avertissement(autorisation));
    }

    public void supprimer(Long id) {
        jeuDonneesRepository.delete(charger(id));
    }

    @Transactional(readOnly = true)
    public JeuDonneesResponse trouver(Long id) {
        return JeuDonneesResponse.from(charger(id));
    }

    @Transactional(readOnly = true)
    public List<JeuDonneesResponse> listerParProducteur(Long producteurId) {
        return jeuDonneesRepository.findByProducteurId(producteurId).stream()
                .map(JeuDonneesResponse::from).toList();
    }

    // ---------- Consultation ----------

    /** Vue partenaire : on verifie d'abord (Feign) que le lecteur est bien un partenaire actif. */
    @Transactional(readOnly = true)
    public List<JeuDonneesResponse> listerPourPartenaire(Long lecteurId) {
        AutorisationProducteur lecteur = autorisationService.verifier(lecteurId);
        if (!lecteur.disponible()) {
            throw new AccesRefuseException(
                    "Impossible de verifier vos droits (Producteurs indisponible) : acces partenaires refuse");
        }
        if (!politiqueVisibilite.peutLireDonneesPartenaires(lecteur)) {
            throw new AccesRefuseException("Acces reserve aux partenaires actifs");
        }
        return jeuDonneesRepository
                .findByVisibiliteEffectiveIn(List.of(Visibilite.PARTENAIRES, Visibilite.PUBLIC)).stream()
                .map(JeuDonneesResponse::from).toList();
    }

    /** Vue publique (future API publique de la Gateway) : aucun appel a Producteurs necessaire. */
    @Transactional(readOnly = true)
    public List<JeuDonneesResponse> listerPublics() {
        return jeuDonneesRepository.findByVisibiliteEffective(Visibilite.PUBLIC).stream()
                .map(JeuDonneesResponse::from).toList();
    }

    // ---------- Outils ----------

    private void appliquer(JeuDonnees jeu, JeuDonneesRequest req, AutorisationProducteur autorisation) {
        jeu.setTitre(req.titre());
        jeu.setDescription(req.description());
        jeu.setFormat(req.format());
        jeu.setCategorie(req.categorie());
        jeu.setVisibiliteDemandee(req.visibiliteDemandee());
        jeu.setVisibiliteEffective(politiqueVisibilite.calculer(req.visibiliteDemandee(), autorisation));
        List<MetadonneeDto> metas = req.metadonnees() == null ? List.of() : req.metadonnees();
        jeu.remplacerMetadonnees(metas.stream().map(MetadonneeDto::versEntite).toList());
    }

    private String avertissement(AutorisationProducteur autorisation) {
        return autorisation.disponible() ? null : AVERTISSEMENT_RESTRICTIF;
    }

    private JeuDonnees charger(Long id) {
        return jeuDonneesRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Jeu de donnees introuvable : " + id));
    }
}
