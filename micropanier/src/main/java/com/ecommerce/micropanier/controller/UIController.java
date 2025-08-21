package com.ecommerce.micropanier.controller;

import com.ecommerce.micropanier.dto.*;
import com.ecommerce.micropanier.entity.CartItem;
import com.ecommerce.micropanier.entity.Panier;
import com.ecommerce.micropanier.service.PanierService;
import com.ecommerce.micropanier.service.UtilisateurService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UIController {

    private final CommandeClient commandeClient;
    private final ProduitFeign produitFeign;
    private final PaiementClient paiementClient;
    private final Statistique statistique;
    private final PanierService panierService;
    private final UtilisateurService utilisateurService;

    public UIController(PanierService panierService, CommandeClient commandeClient, ProduitFeign produitFeign, PaiementClient paiementClient, Statistique statistique, UtilisateurService utilisateurService) {
        this.panierService = panierService;
        this.commandeClient = commandeClient;
        this.produitFeign = produitFeign;
        this.paiementClient = paiementClient;
        this.statistique = statistique;
        this.utilisateurService = utilisateurService;
    }

    // ----------- Gestion des produits -----------

    @GetMapping("/produits")
    public String afficherProduits(Model model) {
        List<Produit> produits = produitFeign.obtenirTousLesProduits();
        model.addAttribute("produits", produits);
        return "produits";
    }

    @GetMapping("/produits/{id}")
    public String afficherProduitParId(@PathVariable Long id, Model model) {
        Produit produit = produitFeign.obtenirProduitParId(id);
        if (produit == null) {
            return "redirect:/produits";
        }
        model.addAttribute("produit", produit);
        return "/user/produit-details";
    }

    @GetMapping("/gererProduit")
            public String gestionProduit(Model model)
    {
        List<Produit> produits = produitFeign.obtenirTousLesProduits ();
        if(!produits.isEmpty()){
        model.addAttribute("produits", produits);
        }
        else {
            model.addAttribute("message", "Il y' a aucun produit");
        }
        return "/admin/gestion-produits";

    }


    @GetMapping("/admin/formProduit")
    public String ajouterProduit(Model model) {
        model.addAttribute("produit", new Produit());
        return "/admin/formProduit";
    }

    @PostMapping("/admin/formProduit")
    public String ajouterProduitAdmin(@ModelAttribute Produit produit,
                                      @RequestParam(value = "image", required = false) MultipartFile image,
                                      RedirectAttributes redirectAttributes) {
        try {
            // Convertir l'objet Produit en JSON
            ObjectMapper objectMapper = new ObjectMapper();
            String produitJson = objectMapper.writeValueAsString(produit);

            // Appel au service Feign pour ajouter le produit avec l'image
            produitFeign.ajouterProduit(produitJson, image);
            redirectAttributes.addFlashAttribute("message", "Produit ajouté avec succès!");
            return "redirect:/admin/formProduit";
        } catch (JsonProcessingException e) {
            redirectAttributes.addFlashAttribute("message", "Erreur lors de l'ajout du produit.");
            e.printStackTrace();
            return "redirect:/admin/formProduit";
        }

          // Redirection pour éviter la soumission multiple
    }


    @GetMapping("/admin/modifierProduit/{id}")
    public String modifierProduit(@PathVariable Long id, Model model) {
        Produit produit = produitFeign.obtenirProduitParId(id);
        model.addAttribute("produit", produit);
        return "/admin/modifierProduit";
    }
    @PostMapping("/admin/modifierProduit/{id}")
    public String modifierProduit(Model model,@PathVariable Long id,
                                  @RequestParam("produit") Produit produitModifie,
                                  @RequestParam(value = "image", required = false) MultipartFile image)
    {
        if( produitFeign.modifierProduit (id, produitModifie, image)!=null)
        {
            model.addAttribute ("message", "Le produit à été modifié avec succès!");
            return "redirect:/admin/gestion-produits";
        }
        else
        {
            model.addAttribute ("errormessage", "L'ajout du produit à échoué !");
            return "redirect:/admin/formProduit";
        }

    }

    // ----------- Gestion des paniers -----------

    // Afficher les paniers d'un utilisateur
    @GetMapping("/paniers/{id}")
    public String afficherPaniersUtilisateur(Model model,@PathVariable Long id) {
        List<Panier> paniers = panierService.obtenirPaniersUtilisateur(id);
        if(paniers==null)
        {
            model.addAttribute ("message","Vous avez aucun panier pour le moment.");
            return "/user/gestion-paniers";
        }
        else {
            model.addAttribute ("paniers", paniers);
            return "/user/gestion-paniers"; // Vue pour afficher les paniers
        }
    }

    // Ajouter un produit au panier
    @PostMapping("/paniers/ajouter")
    public String ajouterProduitPanier(@ModelAttribute("produitId") Long produitId,
                                       @ModelAttribute("quantite") int quantite,
                                       @ModelAttribute("prix") double prix,
                                       @ModelAttribute("utilisateurId") Long utilisateurId, // Vous devez récupérer l'ID de l'utilisateur
                                       Model model) {
        // Créer un nouvel item de panier
        CartItem cartItem = new CartItem();
        cartItem.setProduitId(produitId);
        cartItem.setQuantite(quantite);
        cartItem.setPrix(prix);

        // Créer ou mettre à jour le panier
        Panier panier = panierService.ajouterAuPanier(utilisateurId, cartItem);

        // Ajouter le panier au modèle pour l'afficher dans la vue
        model.addAttribute("panier", panier);

        return "redirect:/user/panier"; // Redirigez vers la page du panier
    }


    // Supprimer un produit du panier
    @PostMapping("/paniers/supprimer/{id}")
    public String supprimerProduitDuPanier(@PathVariable Long id,Model model) {
        panierService.supprimerDuPanier(id);
        model.addAttribute ("message","Le panier a été bien supprimé!");
        return "redirect:/user/gestion-paniers"; // Redirection après suppression
    }

    // ----------- Gestion des commandes -----------

    @PostMapping("/commandes")
    public String ajouterCommandeUser(@ModelAttribute CheckoutDto checkoutDto) {
        commandeClient.creerCommande(checkoutDto);
        return "redirect:/user/confirmation-commande";
    }
    @GetMapping("/clients")
            public String afficherClients(Model model)
    {
        List <Client> clients = commandeClient.obtenirTousLesClients ();
        if (!clients.isEmpty ()){
            model.addAttribute("clients", clients);
            return "/admin/gestion-clients";
        }else{
            model.addAttribute ("message","Aucun client pour le moment.");
            return "/admin/gestion-clients";
        }
    }
    @GetMapping("/commandes")
    public String afficherCommandesUtilisateur(Model model) {
        List<Commande> commandes = commandeClient.obtenirListeCommandes();
        model.addAttribute("commandes", commandes);
        return "/admin/gestion-commandes";
    }

//    @GetMapping("/admin/commandes/{id}")
//    public String modifierCommandeUser(@PathVariable Long id, Model model) {
//        Commande commande = commandeClient.obtenirCommandeParIdCommande (id);
//        model.addAttribute("commande", commande);
//        return "/admin/modifierCommande";
//    }

    @PostMapping("/commandes/{id}")
    public String modifierCommande(@PathVariable Long id, @ModelAttribute Commande commande) {
        commandeClient.modifierCommande(id, commande);
        return "redirect:/admin/gestion-commandes";
    }

    // ----------- Gestion des paiements -----------

    @PostMapping("/paiements/creer")
    public String creerPaiement(@ModelAttribute PaiementRequest paiementRequest) {
        paiementClient.creerPaiement(paiementRequest);
        return "redirect:/produits";
    }

    @GetMapping("/paiements")
    public String listerTousLesPaiements(Model model) {
        List<Paiement> paiements = paiementClient.listerTousLesPaiements();
        model.addAttribute("paiements", paiements);
        return "/user/paiement";
    }

    @GetMapping("/paiements/{id}")
    public String listerTousLesPaiementsParUser(Model model, @PathVariable Long id) {
        List<Paiement> paiements = utilisateurService.listerTousLesPaiementsParClient(id);

        model.addAttribute("paiements", paiements);
        return "/user/paiement";
    }

    // ----------- Statistiques pour l'admin -----------

    @GetMapping("/admin/dasboard")
    public String afficherDashboardAdmin(Model model) {
        StatistiqueVente statsVente = statistique.obtenirMontantTotalVentes();
        List<StatistiqueProduit> produitsVendus = statistique.obtenirProduitsLesPlusVendus();
        List<StatistiqueClient> meilleursClients = statistique.obtenirMeilleursClients();

        // Valeurs par défaut pour les meilleurs clients
        if (meilleursClients == null || meilleursClients.isEmpty()) {
            meilleursClients = new ArrayList<>();
            meilleursClients.add(new StatistiqueClient("Client Inconnu", 0)); // Exemple
        }

        // Valeurs par défaut pour les produits
        if (produitsVendus == null || produitsVendus.isEmpty()) {
            produitsVendus = new ArrayList<>();
            produitsVendus.add(new StatistiqueProduit("Produit Inconnu", 0)); // Exemple
        }

        model.addAttribute("statsVente", statsVente);
        model.addAttribute("produitsVendus", produitsVendus);
        model.addAttribute("meilleursClients", meilleursClients);

        return "/admin/dasboard"; // Corrigez le chemin si nécessaire
    }


}
