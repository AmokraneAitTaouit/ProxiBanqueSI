package com.proxibanque.model;

import com.proxibanque.exception.BanqueException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Agence {
    private String id;
    private LocalDate dateCreation;
    private String gerant;
    private List<Conseiller> conseillers = new ArrayList<>();

    public Agence(String id, String gerant) {
        if (id.length() != 5) throw new BanqueException("L'identifiant d'agence doit faire 5 caractères");
        this.id = id;
        this.gerant = gerant;
        this.dateCreation = LocalDate.now();
    }

    public void ajouterConseiller(Conseiller conseiller) {
        conseillers.add(conseiller);
    }

    public String getId() { return id; }
    public String getGerant() { return gerant; }
    public List<Conseiller> getConseillers() { return conseillers; }
}
