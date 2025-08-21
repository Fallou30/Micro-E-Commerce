package com.ecommerce.microcommerce.repository;

import com.ecommerce.microcommerce.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

//    netstat -aon | findstr :8080
//    taskkill /PID <PID> /F Commande pour trouver et pour stop un processus sur un port donné

}

