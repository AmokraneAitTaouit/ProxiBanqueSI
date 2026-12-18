package com.proxibanque.service;

public class CreditService {

    public double simuler(String type, double montant, int mois) {
        double taux;
        if (type.equals("immobilier")) taux = 0.025;
        else taux = 0.06;
        double t = taux / 12;
        return montant * t / (1 - Math.pow(1 + t, -mois));
    }
}
