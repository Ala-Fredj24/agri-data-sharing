package tn.itbs.agri.donnees.service;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.itbs.agri.donnees.client.AutorisationProducteur;
import tn.itbs.agri.donnees.client.ProducteursClient;
import tn.itbs.agri.donnees.exception.RessourceIntrouvableException;

/**
 * Appel synchrone (OpenFeign) vers Producteurs, protege par Resilience4j :
 *  - timeout  : configure sur le client Feign (connect/read timeout)
 *  - retry    : on rappelle jusqu'a 3 fois en cas d'erreur passagere
 *  - circuit breaker : apres trop d'echecs, on n'appelle plus pendant un moment
 *  - fallback : si tout echoue, politique la plus restrictive
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AutorisationService {

    public static final String PRODUCTEURS = "producteurs";

    private final ProducteursClient producteursClient;

    @Retry(name = PRODUCTEURS, fallbackMethod = "autorisationIndisponible")
    @CircuitBreaker(name = PRODUCTEURS)
    public AutorisationProducteur verifier(Long producteurId) {
        log.info("Appel Feign -> producteurs-service : autorisation du producteur {}", producteurId);
        return producteursClient.getAutorisation(producteurId);
    }

    /**
     * Fallback : meme parametres + l'exception. Appele quand l'appel a definitivement echoue
     * (service arrete, timeout, circuit ouvert...).
     */
    private AutorisationProducteur autorisationIndisponible(Long producteurId, Throwable t) {
        if (t instanceof FeignException.NotFound) {
            // Ce n'est pas une panne : le producteur n'existe tout simplement pas.
            throw new RessourceIntrouvableException("Producteur introuvable : " + producteurId);
        }
        log.warn("Producteurs indisponible ({}) : politique la plus restrictive appliquee pour le producteur {}",
                t.getClass().getSimpleName(), producteurId);
        return AutorisationProducteur.indisponible(producteurId);
    }
}
