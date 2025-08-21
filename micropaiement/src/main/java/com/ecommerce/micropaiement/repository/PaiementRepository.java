package com.ecommerce.micropaiement.repository;

import com.ecommerce.micropaiement.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement,Long> {
    Paiement findByIdCommande(Long id);
}
