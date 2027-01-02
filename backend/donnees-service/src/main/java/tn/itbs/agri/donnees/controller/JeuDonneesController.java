package tn.itbs.agri.donnees.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.itbs.agri.donnees.dto.JeuDonneesRequest;
import tn.itbs.agri.donnees.dto.JeuDonneesResponse;
import tn.itbs.agri.donnees.service.JeuDonneesService;

import java.util.List;

@RestController
@RequestMapping("/api/donnees")
@RequiredArgsConstructor
public class JeuDonneesController {

    private final JeuDonneesService jeuDonneesService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JeuDonneesResponse creer(@Valid @RequestBody JeuDonneesRequest req) {
        return jeuDonneesService.creer(req);
    }

    @GetMapping("/{id}")
    public JeuDonneesResponse trouver(@PathVariable Long id) {
        return jeuDonneesService.trouver(id);
    }

    @PutMapping("/{id}")
    public JeuDonneesResponse modifier(@PathVariable Long id, @Valid @RequestBody JeuDonneesRequest req) {
        return jeuDonneesService.modifier(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        jeuDonneesService.supprimer(id);
    }

    /** Tous les jeux d'un producteur (vue du proprietaire). */
    @GetMapping("/producteur/{producteurId}")
    public List<JeuDonneesResponse> parProducteur(@PathVariable Long producteurId) {
        return jeuDonneesService.listerParProducteur(producteurId);
    }

    /** Jeux visibles par un partenaire (PARTENAIRES + PUBLIC). */
    @GetMapping("/partenaires")
    public List<JeuDonneesResponse> pourPartenaire(@RequestParam Long lecteurId) {
        return jeuDonneesService.listerPourPartenaire(lecteurId);
    }

    /** Jeux PUBLIC uniquement (sera expose par l'API publique de la Gateway). */
    @GetMapping("/public")
    public List<JeuDonneesResponse> publics() {
        return jeuDonneesService.listerPublics();
    }
}
