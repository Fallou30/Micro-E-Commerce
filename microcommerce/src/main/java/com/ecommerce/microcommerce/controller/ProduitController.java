package com.ecommerce.microcommerce.controller;

import com.ecommerce.microcommerce.entity.Produit;
import com.ecommerce.microcommerce.service.ProduitService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Api("API pour les opérations CRUD sur les produits.")
@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService produitService;
    private final Path imageStoragePath = Paths.get("src/main/resources/templates/static/images/");

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
        // Créer le dossier pour les images si nécessaire
        try {
            Files.createDirectories(imageStoragePath);
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la création du répertoire pour les images", e);
        }
    }

    // Créer un produit
    @PostMapping
    public ResponseEntity<Produit> creerProduit(
            @RequestPart("produit") String produitJson,
            @RequestPart(value = "image", required = false) MultipartFile image) {
        try {
            // Désérialisation de l'objet JSON en instance de Produit
            ObjectMapper objectMapper = new ObjectMapper();
            Produit produit = objectMapper.readValue(produitJson, Produit.class);

            // Enregistrer l'image sur le serveur uniquement si elle est fournie
            if (image != null && !image.isEmpty()) {
                Path imagePath = imageStoragePath.resolve(Objects.requireNonNull(image.getOriginalFilename()));
                Files.copy(image.getInputStream(), imagePath, StandardCopyOption.REPLACE_EXISTING);
                produit.setUrlPhoto(image.getOriginalFilename()); // Enregistrer le nom de l'image
            }

            Produit nouveauProduit = produitService.creerProduit(produit);
            return ResponseEntity.ok(nouveauProduit);
        } catch (IOException e) {
            return ResponseEntity.status(500).body(null); // Gestion des erreurs
        }
    }

    // Supprimer un produit par ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerProduit(@PathVariable Long id) {
        produitService.supprimerProduit(id);
        return ResponseEntity.noContent().build();
    }

    // Supprimer tous les produits
    @DeleteMapping
    public ResponseEntity<Void> supprimerProduits() {
        produitService.supprimerProduits();
        return ResponseEntity.noContent().build();
    }

    // Lister tous les produits
    @GetMapping
    public ResponseEntity<List<Produit>> listerTousLesProduits() {
        List<Produit> produits = produitService.listerTousLesProduits();
        return ResponseEntity.ok(produits);
    }

    // Récupérer un produit par son ID
    @ApiOperation(value = "Récupère un produit grâce à son ID à condition que celui-ci soit en stock!")
    @GetMapping("/{id}")
    public ResponseEntity<Produit> recupererProduitParId(@PathVariable Long id) {
        Optional<Produit> produit = produitService.recupererProduitParId(id);
        return produit.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Mettre à jour le stock d'un produit
    @PutMapping("/{id}/stock")
    public ResponseEntity<Produit> mettreAJourStock(@PathVariable Long id, @RequestParam int nouvelleQuantite) {
        Produit produit = produitService.mettreAJourStock(id, nouvelleQuantite);
        if (produit != null) {
            return ResponseEntity.ok(produit);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Modifier un produit par ID
    @PutMapping("/{id}")
    public ResponseEntity<Produit> modifierProduit(
            @PathVariable Long id,
            @RequestParam("produit") String produitJson,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        try {
            // Désérialiser le produit modifié
            ObjectMapper objectMapper = new ObjectMapper();
            Produit produitModifie = objectMapper.readValue(produitJson, Produit.class);

            // Traiter l'image si elle est fournie
            if (image != null && !image.isEmpty()) {
                Path imagePath = imageStoragePath.resolve(Objects.requireNonNull(image.getOriginalFilename()));
                Files.copy(image.getInputStream(), imagePath, StandardCopyOption.REPLACE_EXISTING);
                produitModifie.setUrlPhoto(image.getOriginalFilename());
            }

            Produit produit = produitService.modifierProduit(id, produitModifie,image);
            return ResponseEntity.ok(produit);
        } catch (IOException e) {
            return ResponseEntity.status(500).body(null); // Gestion des erreurs
        }
    }
    @PutMapping("/urlPhoto")
    public ResponseEntity<List<Produit>> mettreAJourUrlPhoto() {
        List<Produit> produitsMisAJour = produitService.mettreAJourUrlPhotoPourTousLesProduits();
        return ResponseEntity.ok(produitsMisAJour); // Renvoyer la liste des produits mis à jour
    }
    // Servir les images des produits
    @GetMapping("/images/{filename}")
    public ResponseEntity<Resource> afficherImageProduit(@PathVariable String filename) {
        try {
            Path file = imageStoragePath.resolve(filename);
            Resource resource = new UrlResource(file.toUri());

            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

}
