package com.ecommerce.micropaiement.repository;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "produit-service", url = "http://localhost:8080") // Remplacez par l'URL de votre microservice
public interface ProduitClient {

    @PutMapping("/api/produits/{id}/stock")
    ResponseEntity<Void> mettreAJourStock(@PathVariable("id") Long idProduit, @RequestParam("nouvelleQuantite") int nouvelleQuantite);

    // Classe interne pour représenter la requête de mise à jour du stock
    class StockUpdateRequest {
        private int quantite;

        public int getQuantite() {
            return quantite;
        }

        public void setQuantite(int quantite) {
            this.quantite = quantite;
        }
    }
}
