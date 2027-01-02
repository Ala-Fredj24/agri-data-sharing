package tn.itbs.agri.producteurs.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.itbs.agri.producteurs.dto.AutorisationResponse;
import tn.itbs.agri.producteurs.dto.ProducteurRequest;
import tn.itbs.agri.producteurs.dto.ProducteurResponse;
import tn.itbs.agri.producteurs.entity.Consentement;
import tn.itbs.agri.producteurs.entity.Producteur;
import tn.itbs.agri.producteurs.entity.StatutProducteur;
import tn.itbs.agri.producteurs.exception.EmailDejaUtiliseException;
import tn.itbs.agri.producteurs.exception.RessourceIntrouvableException;
import tn.itbs.agri.producteurs.repository.ProducteurRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProducteurService {

    private final ProducteurRepository producteurRepository;

    @Transactional(readOnly = true)
    public List<ProducteurResponse> lister() {
        return producteurRepository.findAll().stream().map(ProducteurResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ProducteurResponse trouver(Long id) {
        return ProducteurResponse.from(charger(id));
    }

    @Transactional(readOnly = true)
    public AutorisationResponse autorisation(Long id) {
        return AutorisationResponse.from(charger(id));
    }

    public ProducteurResponse creer(ProducteurRequest req) {
        if (producteurRepository.existsByEmail(req.email())) {
            throw new EmailDejaUtiliseException(req.email());
        }
        Producteur p = Producteur.builder()
                .nom(req.nom())
                .email(req.email())
                .region(req.region())
                .role(req.role())
                .statut(StatutProducteur.ACTIF)       // un nouveau producteur est actif
                .consentement(Consentement.AUCUN)     // et ne partage rien par defaut
                .build();
        return ProducteurResponse.from(producteurRepository.save(p));
    }

    public ProducteurResponse modifier(Long id, ProducteurRequest req) {
        Producteur p = charger(id);
        if (!p.getEmail().equals(req.email()) && producteurRepository.existsByEmail(req.email())) {
            throw new EmailDejaUtiliseException(req.email());
        }
        p.setNom(req.nom());
        p.setEmail(req.email());
        p.setRegion(req.region());
        p.setRole(req.role());
        return ProducteurResponse.from(p);
    }

    public void supprimer(Long id) {
        producteurRepository.delete(charger(id));
    }

    public ProducteurResponse changerConsentement(Long id, Consentement consentement) {
        Producteur p = charger(id);
        p.setConsentement(consentement);
        return ProducteurResponse.from(p);
    }

    public ProducteurResponse changerStatut(Long id, StatutProducteur statut) {
        Producteur p = charger(id);
        p.setStatut(statut);
        return ProducteurResponse.from(p);
    }

    Producteur charger(Long id) {
        return producteurRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Producteur introuvable : " + id));
    }
}
