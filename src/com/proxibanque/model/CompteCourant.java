package com.proxibanque.model;

public class CompteCourant extends Compte {
    private double decouvert = 1000;

    public CompteCourant(String numero, double solde) {
        super(numero, solde);
    }

    public double getSoldeMinimum() {
        return -decouvert;
    }
}
