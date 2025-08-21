package com.ecommerce.microvente.repository;

import com.ecommerce.microvente.entity.Produit;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="produit-service", url = "http://localhost:8080")
public interface ProduitClient {

    @GetMapping("/api/produits/{id}")
    Produit getProduitById(@PathVariable("id") Long produitId);
}
