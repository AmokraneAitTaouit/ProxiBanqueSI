package com.proxibanque.service;

import com.proxibanque.model.Agence;
import com.proxibanque.model.Client;
import com.proxibanque.model.Conseiller;

public class AuditService {

    public void auditer(Agence agence) {
        System.out.println("Audit de l'agence " + agence.getId());
        int anomalies = 0;
        for (Conseiller conseiller : agence.getConseillers()) {
            for (Client c : conseiller.getClients()) {
                if (c.getCompteCourant() == null) continue;
                double solde = c.getCompteCourant().getSolde();
                double limite = c.isEntreprise() ? -50000 : -5000;
                if (solde < limite) {
                    System.out.println("Anomalie : " + c.getNom() + " solde " + solde + " €");
                    anomalies++;
                }
            }
        }
        System.out.println(anomalies + " anomalie(s) trouvée(s)");
    }
}
