package com.ecommerce.microcommerce.service;

import com.ecommerce.microcommerce.entity.Produit;
import com.ecommerce.microcommerce.repository.ProduitRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {

    private static final Logger logger = LoggerFactory.getLogger(ProduitService.class);
    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    public Produit creerProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    public void supprimerProduit(Long id) {
        produitRepository.deleteById(id);
    }

    public List<Produit> listerTousLesProduits() {
        return produitRepository.findAll();
    }

    public Optional<Produit> recupererProduitParId(Long id) {
        return produitRepository.findById(id);
    }

    public Produit mettreAJourStock(Long id, int nouvelleQuantite) {
        Optional<Produit> produitOptional = produitRepository.findById(id);
        if (produitOptional.isPresent()) {
            Produit produit = produitOptional.get();
            produit.setQuantite(nouvelleQuantite);
            return produitRepository.save(produit);
        }
        return null;
    }

    public Produit modifierProduit(Long id, Produit produitModifie, MultipartFile nouvelleImage) {
        Optional<Produit> produitExistant = produitRepository.findById(id);

        if (produitExistant.isPresent()) {
            Produit produit = produitExistant.get();
            // Mise à jour des informations du produit
            produit.setNom(produitModifie.getNom());
            produit.setDescription(produitModifie.getDescription());
            produit.setPrix(produitModifie.getPrix());
            produit.setQuantite(produitModifie.getQuantite());

            // Gestion de la nouvelle image si fournie
            if (nouvelleImage != null && !nouvelleImage.isEmpty()) {
                try {
                    // Supprimer l'ancienne image
                    supprimerAncienneImage(produit.getUrlPhoto());

                    // Enregistrer la nouvelle image
                    String nouveauCheminImage = enregistrerNouvelleImage(nouvelleImage);
                    produit.setUrlPhoto(nouveauCheminImage); // Met à jour le chemin de l'image
                } catch (IOException e) {
                    logger.error("Erreur lors de l'enregistrement de l'image : {}", e.getMessage());
                    // Vous pourriez également renvoyer une erreur ici
                }
            }

            // Sauvegarde du produit modifié
            return produitRepository.save(produit);
        } else {
            return null; // Le produit n'existe pas
        }
    }

    private void supprimerAncienneImage(String cheminImage) {
        if (cheminImage != null) {
            File ancienneImage = new File(cheminImage);
            if (ancienneImage.exists()) {
                boolean estSupprime = ancienneImage.delete(); // Supprime l'ancienne image
                if (!estSupprime) {
                    logger.warn("La suppression de l'image {} a échoué.", cheminImage);
                }
            }
        }
    }

    private String enregistrerNouvelleImage(MultipartFile nouvelleImage) throws IOException {
        String imageDirectory = "src/main/resources/templates/static/images/";
        String nouveauCheminImage = imageDirectory + nouvelleImage.getOriginalFilename();
        File imageFile = new File(nouveauCheminImage);

        // Créer le répertoire si nécessaire
        File parentDirectory = imageFile.getParentFile();
        if (!parentDirectory.exists()) {
            boolean created = parentDirectory.mkdirs();
            if (!created) {
                logger.warn("Le répertoire {} n'a pas pu être créé.", parentDirectory.getAbsolutePath());
            }
        }

        // Déplacer la nouvelle image
        nouvelleImage.transferTo(imageFile);
        return nouvelleImage.getOriginalFilename();
    }

    public void supprimerProduits() {

        produitRepository.deleteAll ();
    }
    public List<Produit> mettreAJourUrlPhotoPourTousLesProduits() {
        List<Produit> produits = produitRepository.findAll();

        for (Produit produit : produits) {
            String urlPhoto = produit.getUrlPhoto();
            if (urlPhoto != null && urlPhoto.contains("\\")) {
                // Extraire uniquement le nom de fichier à partir du chemin complet
                String nomImage = urlPhoto.substring(urlPhoto.lastIndexOf("\\") + 1);
                produit.setUrlPhoto(nomImage);
                // Sauvegarder la modification dans la base de données
                produitRepository.save(produit);
            }
        }
        return produits; // Retourner la liste des produits mis à jour
    }
}


