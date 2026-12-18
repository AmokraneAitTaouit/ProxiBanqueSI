package com.proxibanque.model;

import com.proxibanque.exception.BanqueException;
import java.util.ArrayList;
import java.util.List;

public class Conseiller {
    private String nom;
    private List<Client> clients = new ArrayList<>();

    public Conseiller(String nom) {
        this.nom = nom;
    }

    public void ajouterClient(Client client) {
        if (clients.size() >= 10) throw new BanqueException("Un conseiller ne peut pas avoir plus de 10 clients");
        clients.add(client);
    }

    public String getNom() { return nom; }
    public List<Client> getClients() { return clients; }
}
