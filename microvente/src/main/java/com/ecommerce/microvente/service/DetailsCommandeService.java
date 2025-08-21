package com.ecommerce.microvente.service;

import com.ecommerce.microvente.entity.DetailsCommande;
import com.ecommerce.microvente.entity.Produit;
import com.ecommerce.microvente.repository.DetailsCommandeRepository;
import com.ecommerce.microvente.repository.ProduitClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class DetailsCommandeService {
    private final DetailsCommandeRepository detailsCommandeRepository;
    private final ProduitClient produitClient;

    public DetailsCommandeService(DetailsCommandeRepository detailsCommandeRepository, ProduitClient produitClient) {
        this.detailsCommandeRepository = detailsCommandeRepository;
        this.produitClient = produitClient;
    }


}

