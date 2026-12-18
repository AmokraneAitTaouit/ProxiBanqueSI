package com.proxibanque.model;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private boolean entreprise;
    private CompteCourant compteCourant;
    private CompteEpargne compteEpargne;
    private Carte carte;

    public Client(int id, String nom, String prenom, String adresse, String codePostal,
                  String ville, String telephone, boolean entreprise) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.codePostal = codePostal;
        this.ville = ville;
        this.telephone = telephone;
        this.entreprise = entreprise;
    }

    public double getPatrimoine() {
        double total = 0;
        if (compteCourant != null) total += compteCourant.getSolde();
        if (compteEpargne != null) total += compteEpargne.getSolde();
        return total;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public boolean isEntreprise() { return entreprise; }
    public CompteCourant getCompteCourant() { return compteCourant; }
    public CompteEpargne getCompteEpargne() { return compteEpargne; }
    public Carte getCarte() { return carte; }

    public void setAdresse(String adresse) { this.adresse = adresse; }
    public void setVille(String ville) { this.ville = ville; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setCompteCourant(CompteCourant c) { this.compteCourant = c; }
    public void setCompteEpargne(CompteEpargne c) { this.compteEpargne = c; }
    public void setCarte(Carte carte) { this.carte = carte; }

    public String toString() {
        return id + " - " + prenom + " " + nom + " (" + ville + ") patrimoine : " + getPatrimoine() + " €";
    }
}
