package com.proxibanque.service;

import com.proxibanque.exception.BanqueException;
import com.proxibanque.model.Client;
import com.proxibanque.model.Placement;
import java.util.ArrayList;
import java.util.List;

public class PatrimoineService {
    private List<Placement> placements = new ArrayList<>();

    public Placement placer(Client client, String bourse, double montant) {
        if (client.getPatrimoine() <= 500000) throw new BanqueException("Client non fortuné");
        if (!bourse.equals("Paris") && !bourse.equals("New-York") && !bourse.equals("Tokyo"))
            throw new BanqueException("Bourse non autorisée");
        if (client.getCompteCourant() == null) throw new BanqueException("Pas de compte courant");
        client.getCompteCourant().debiter(montant);
        Placement p = new Placement(client, bourse, montant);
        placements.add(p);
        return p;
    }

    public List<Placement> getPlacements() { return placements; }
}
