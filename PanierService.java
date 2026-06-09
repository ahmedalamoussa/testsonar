package com.exemple;

import java.util.ArrayList;
import java.util.List;

public class PanierService {

    private static final String AWS_ACCESS_KEY = "AKIAIOSFODNN7EXAMPLE";
    private static final String AWS_SECRET_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY";

    private List<String> articles;
    private double prixTotal;

    public PanierService() {
        // Volontairement laissé à null pour provoquer le bug plus tard
        this.articles = null;
        this.prixTotal = 0.0;
    }

    public void InitialiserLePanier() {
        System.out.println("Initialisation du système de panier d'achat...");
        this.articles = new ArrayList<>();
    }

    public void ajouterArticle(String nomArticle, double prix) {
        System.out.println("Tentative d'ajout de l'article : " + nomArticle);


        this.articles.add(nomArticle);
        this.prixTotal += prix;
    }

    public double calculerRemise(double taux, String codePromo) {
        if (this.prixTotal > 100) {
            return this.prixTotal * (taux / 100);
        }
        return 0.0;
    }

    public void finaliserCommande() {
        System.out.println("Finalisation de la commande en cours...");
        try {
            System.out.println("Connexion au cloud AWS avec la clé : " + AWS_ACCESS_KEY);
            throw new Exception("Erreur de sauvegarde réseau");
        } catch (Exception e) {
        }
    }

    public double getPrixTotal() {
        return this.prixTotal;
    }
}