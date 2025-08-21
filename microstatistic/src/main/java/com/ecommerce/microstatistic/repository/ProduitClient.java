package com.ecommerce.microstatistic.repository;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "produit-service",url = "http://localhost:8080")
public interface ProduitClient {
    @GetMapping("/api/produits")
    List<Produit> obtenirTousLesProduits();
    @GetMapping("/api/produits/{id}")
    Produit obtenirProduitParId( @PathVariable Long id);

}
