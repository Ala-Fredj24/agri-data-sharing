package tn.itbs.agri.donnees.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itbs.agri.donnees.entity.JeuDonnees;
import tn.itbs.agri.donnees.entity.Visibilite;

import java.util.Collection;
import java.util.List;

public interface JeuDonneesRepository extends JpaRepository<JeuDonnees, Long> {

    List<JeuDonnees> findByProducteurId(Long producteurId);

    List<JeuDonnees> findByVisibiliteEffective(Visibilite visibilite);

    List<JeuDonnees> findByVisibiliteEffectiveIn(Collection<Visibilite> visibilites);
}
