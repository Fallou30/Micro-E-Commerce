package com.ecommerce.micropanier.dto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@FeignClient(name = "produit-service",url = "http://localhost:8080")
public interface ProduitFeign {

        @GetMapping("/api/produits")
        List<Produit> obtenirTousLesProduits();
        @GetMapping("/api/produits/{id}")
        Produit obtenirProduitParId( @PathVariable Long id);
    @PostMapping(value = "/api/produits", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<Produit> ajouterProduit(@RequestPart("produit") String produitJson,
                                           @RequestPart(value = "image", required = false) MultipartFile image);
    @PutMapping("/{id}")
    ResponseEntity<Produit> modifierProduit(@PathVariable Long id,
                                                   @RequestParam("produit") Produit produitModifie,
                                                   @RequestParam(value = "image", required = false) MultipartFile image);
    @DeleteMapping("/api/produits/{id}")
    void supprimerProduit(@PathVariable Long id);
    @PutMapping("/{id}/stock")
    ResponseEntity<Produit> mettreAJourStock(@PathVariable Long id, @RequestParam int nouvelleQuantite) ;
}
