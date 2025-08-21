package com.ecommerce.microvente.repository;

import com.ecommerce.microvente.entity.Client;
import com.ecommerce.microvente.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande,Long> {
    List<Commande> findAllByClient(Client client);
}
