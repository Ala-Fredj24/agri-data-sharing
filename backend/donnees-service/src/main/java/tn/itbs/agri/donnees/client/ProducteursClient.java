package tn.itbs.agri.donnees.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client OpenFeign : "le telephone" vers le service Producteurs.
 * name = le NOM LOGIQUE dans Eureka (pas d'adresse IP) -> repartition de charge cote client.
 */
@FeignClient(name = "producteurs-service", path = "/api/producteurs")
public interface ProducteursClient {

    @GetMapping("/{id}/autorisation")
    AutorisationProducteur getAutorisation(@PathVariable("id") Long id);
}
