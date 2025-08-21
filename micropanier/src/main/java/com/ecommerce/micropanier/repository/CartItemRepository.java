package com.ecommerce.micropanier.repository;

import com.ecommerce.micropanier.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Long findByProduitId(Long produitId);
}
