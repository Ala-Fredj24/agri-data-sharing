package tn.itbs.agri.producteurs.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.itbs.agri.producteurs.dto.AutorisationResponse;
import tn.itbs.agri.producteurs.dto.ConsentementRequest;
import tn.itbs.agri.producteurs.dto.ProducteurRequest;
import tn.itbs.agri.producteurs.dto.ProducteurResponse;
import tn.itbs.agri.producteurs.dto.StatutRequest;
import tn.itbs.agri.producteurs.service.ProducteurService;

import java.util.List;

@RestController
@RequestMapping("/api/producteurs")
@RequiredArgsConstructor
public class ProducteurController {

    private final ProducteurService producteurService;

    @GetMapping
    public List<ProducteurResponse> lister() {
        return producteurService.lister();
    }

    @GetMapping("/{id}")
    public ProducteurResponse trouver(@PathVariable Long id) {
        return producteurService.trouver(id);
    }

    /** Appele par DonneesPartagees (OpenFeign) pour verifier les autorisations d'un producteur. */
    @GetMapping("/{id}/autorisation")
    public AutorisationResponse autorisation(@PathVariable Long id) {
        return producteurService.autorisation(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProducteurResponse creer(@Valid @RequestBody ProducteurRequest req) {
        return producteurService.creer(req);
    }

    @PutMapping("/{id}")
    public ProducteurResponse modifier(@PathVariable Long id, @Valid @RequestBody ProducteurRequest req) {
        return producteurService.modifier(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        producteurService.supprimer(id);
    }

    @PatchMapping("/{id}/consentement")
    public ProducteurResponse changerConsentement(@PathVariable Long id,
                                                  @Valid @RequestBody ConsentementRequest req) {
        return producteurService.changerConsentement(id, req.consentement());
    }

    @PatchMapping("/{id}/statut")
    public ProducteurResponse changerStatut(@PathVariable Long id, @Valid @RequestBody StatutRequest req) {
        return producteurService.changerStatut(id, req.statut());
    }
}
