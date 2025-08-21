package com.ecommerce.microvente.service;

import com.ecommerce.microvente.entity.Client;
import com.ecommerce.microvente.entity.Commande;
import com.ecommerce.microvente.repository.ClientRepository;
import com.ecommerce.microvente.repository.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private CommandeRepository commandeRepository;

    public Client creerClient(Client client) {
        return clientRepository.save(client);
    }

    public List<Client> listerTousLesClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> recupererClientParId(Long id) {
        return clientRepository.findById(id);
    }

    public Optional<Client> recupererClientParIdCommande(Long id) {
        Commande commande= commandeRepository.findById (id).orElse(null);
        
        return clientRepository.findById (commande != null ? commande.getClient ( ).getIdclient ( ) : null);
    }


    public Client modifierClient(Long id, Client clientupdate) {
         Client client =clientRepository.findById (id).orElse(null);

        if (client != null) {
            client.setEmail (clientupdate.getEmail ());
            client.setNom (clientupdate.getNom ());
            return clientRepository.save(client);
        }

            return null;
    }

    public void supprimerCleintParId(Long id) {
        clientRepository.deleteById(id);
    }

    public Optional<Client> recupererClientParEmail(String email) {
        Client client = clientRepository.findByEmail (email).orElse (null);
        if (client != null) {
            return Optional.of(client);
        }
        else
            return Optional.empty();
    }

}
