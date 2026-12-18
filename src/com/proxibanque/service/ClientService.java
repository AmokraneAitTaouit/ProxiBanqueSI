package com.proxibanque.service;

import com.proxibanque.exception.BanqueException;
import com.proxibanque.model.Client;
import com.proxibanque.model.Conseiller;

public class ClientService {

    public void creer(Conseiller conseiller, Client client) {
        conseiller.ajouterClient(client);
    }

    public Client lire(Conseiller conseiller, int id) {
        for (Client c : conseiller.getClients()) {
            if (c.getId() == id) return c;
        }
        throw new BanqueException("Client introuvable : " + id);
    }

    public void modifier(Conseiller conseiller, int id, String adresse, String ville, String telephone) {
        Client c = lire(conseiller, id);
        c.setAdresse(adresse);
        c.setVille(ville);
        c.setTelephone(telephone);
    }

    public void supprimer(Conseiller conseiller, int id) {
        Client c = lire(conseiller, id);
        c.setCompteCourant(null);
        c.setCompteEpargne(null);
        if (c.getCarte() != null) c.getCarte().setActive(false);
        conseiller.getClients().remove(c);
    }
}
