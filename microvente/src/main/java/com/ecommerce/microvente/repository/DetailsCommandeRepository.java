package com.ecommerce.microvente.repository;

import com.ecommerce.microvente.entity.DetailsCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailsCommandeRepository extends JpaRepository<DetailsCommande,Long> {
}
