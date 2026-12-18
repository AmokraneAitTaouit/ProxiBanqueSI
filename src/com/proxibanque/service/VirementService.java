package com.proxibanque.service;

import com.proxibanque.exception.BanqueException;
import com.proxibanque.model.Compte;

public class VirementService {

    public void virer(Compte source, Compte destination, double montant) {
        if (source == destination) throw new BanqueException("Virement vers le même compte impossible");
        source.debiter(montant);
        destination.crediter(montant);
    }
}
