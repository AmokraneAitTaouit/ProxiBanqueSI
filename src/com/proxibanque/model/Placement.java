package com.proxibanque.model;

public class Placement {
    private Client client;
    private String bourse;
    private double montant;

    public Placement(Client client, String bourse, double montant) {
        this.client = client;
        this.bourse = bourse;
        this.montant = montant;
    }

    public String toString() {
        return client.getNom() + " a placé " + montant + " € à " + bourse;
    }
}
