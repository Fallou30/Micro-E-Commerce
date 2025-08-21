package com.ecommerce.microvente.controller;

import com.ecommerce.microvente.entity.Client;
import com.ecommerce.microvente.service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public ResponseEntity<Client> creerClient(@RequestBody Client client) {
        Client nouveauClient = clientService.creerClient(client);
        return ResponseEntity.ok(nouveauClient);
    }

    @GetMapping
    public ResponseEntity<List<Client>> listerTousLesClients() {
        List<Client> clients = clientService.listerTousLesClients();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> recupererClientParId(@PathVariable Long id) {
        Optional<Client> client = clientService.recupererClientParId(id);
        return client.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/{id}/commande")
    public ResponseEntity<Client> recupererClientParIdCommande(@PathVariable Long id) {
        Optional<Client> client = clientService.recupererClientParIdCommande(id);
        return client.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/email")
    public ResponseEntity<Client> recupererClientParEmail(@RequestParam String email) {
        Optional<Client> client = clientService.recupererClientParEmail(email);
        return client.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Client> modifierClient(@PathVariable Long id, @RequestBody Client client)
    {
        Client clientmodifie=clientService.modifierClient(id,client);
        return ResponseEntity.ok(clientmodifie);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerClientParId(@PathVariable Long id) {
        clientService.supprimerCleintParId(id);
        return ResponseEntity.noContent().build();
    }

}

