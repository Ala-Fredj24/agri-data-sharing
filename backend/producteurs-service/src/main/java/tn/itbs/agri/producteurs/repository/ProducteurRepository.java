package tn.itbs.agri.producteurs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.agri.producteurs.entity.Producteur;

import java.util.Optional;

public interface ProducteurRepository extends JpaRepository<Producteur, Long> {

    Optional<Producteur> findByEmail(String email);

    boolean existsByEmail(String email);
}
