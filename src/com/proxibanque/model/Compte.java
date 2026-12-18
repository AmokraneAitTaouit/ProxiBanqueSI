package com.proxibanque.model;

import com.proxibanque.exception.BanqueException;
import java.time.LocalDate;

public abstract class Compte {
    protected String numero;
    protected double solde;
    protected LocalDate dateOuverture;

    public Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
        this.dateOuverture = LocalDate.now();
    }

    public abstract double getSoldeMinimum();

    public void debiter(double montant) {
        if (montant <= 0) throw new BanqueException("Montant invalide");
        if (solde - montant < getSoldeMinimum()) throw new BanqueException("Solde insuffisant sur " + numero);
        solde = solde - montant;
    }

    public void crediter(double montant) {
        if (montant <= 0) throw new BanqueException("Montant invalide");
        solde = solde + montant;
    }

    public String getNumero() { return numero; }
    public double getSolde() { return solde; }
}
