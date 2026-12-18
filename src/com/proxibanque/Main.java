package com.proxibanque;

import com.proxibanque.exception.BanqueException;
import com.proxibanque.model.*;
import com.proxibanque.service.*;

public class Main {
    public static void main(String[] args) {
        ClientService clientService = new ClientService();
        VirementService virementService = new VirementService();
        PatrimoineService patrimoineService = new PatrimoineService();
        CreditService creditService = new CreditService();
        AuditService auditService = new AuditService();

        Agence agence = new Agence("AG001", "Durand");
        Conseiller conseiller = new Conseiller("Martin");
        agence.ajouterConseiller(conseiller);

        Client alice = new Client(1, "Dupont", "Alice", "1 rue de Paris", "75001", "Paris", "0600000001", false);
        alice.setCompteCourant(new CompteCourant("CC1", 600000));
        alice.setCompteEpargne(new CompteEpargne("CE1", 10000));
        alice.setCarte(new Carte("Visa Premier"));

        Client bob = new Client(2, "Leroy", "Bob", "2 rue de Lyon", "69001", "Lyon", "0600000002", false);
        bob.setCompteCourant(new CompteCourant("CC2", 500));
        bob.setCarte(new Carte("Visa Electron"));

        clientService.creer(conseiller, alice);
        clientService.creer(conseiller, bob);

        System.out.println("--- Clients ---");
        for (Client c : conseiller.getClients()) System.out.println(c);

        System.out.println("--- Virement ---");
        virementService.virer(alice.getCompteCourant(), bob.getCompteCourant(), 1000);
        System.out.println("Bob : " + bob.getCompteCourant().getSolde() + " €");
        try {
            virementService.virer(bob.getCompteCourant(), alice.getCompteCourant(), 5000);
        } catch (BanqueException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("--- Placement ---");
        System.out.println(patrimoineService.placer(alice, "Tokyo", 50000));
        try {
            patrimoineService.placer(bob, "Paris", 100);
        } catch (BanqueException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("--- Crédit ---");
        System.out.printf("Mensualité immobilier 200000 € sur 240 mois : %.2f €%n", creditService.simuler("immobilier", 200000, 240));
        System.out.printf("Mensualité consommation 10000 € sur 48 mois : %.2f €%n", creditService.simuler("consommation", 10000, 48));

        System.out.println("--- Audit ---");
        auditService.auditer(agence);

        System.out.println("--- Suppression ---");
        clientService.supprimer(conseiller, 2);
        System.out.println("Carte de Bob active : " + bob.getCarte().isActive());
        System.out.println("Clients restants : " + conseiller.getClients().size());
    }
}
