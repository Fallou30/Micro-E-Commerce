package com.ecommerce.micropanier.repository;

import com.ecommerce.micropanier.entity.Panier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PanierRepository extends JpaRepository<Panier, Long> {
    Panier findByUtilisateurId(Long id);

    List<Panier> findAllByUtilisateurId(Long utilisateurId);
}
