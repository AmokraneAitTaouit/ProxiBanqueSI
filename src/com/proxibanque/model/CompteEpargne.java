package com.proxibanque.model;

public class CompteEpargne extends Compte {
    private double taux = 0.03;

    public CompteEpargne(String numero, double solde) {
        super(numero, solde);
    }

    public double getSoldeMinimum() {
        return 0;
    }

    public double getTaux() { return taux; }
}
