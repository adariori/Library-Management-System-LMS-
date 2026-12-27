package com.lms.modele;

import java.util.Objects;
import java.util.regex.Pattern;

public class Livre {
    private static final Pattern ISBN_CHIFFRES = Pattern.compile("\\d{10}|\\d{13}");

    private final String isbn;
    private final String titre;
    private final String auteur;
    private final Categorie categorie;
    private final int annee;
    private final int exemplairesTotal;
    private int exemplairesDisponibles;

    public Livre(String isbn, String titre, String auteur, Categorie categorie, int annee, int exemplaires) {
        if (isbn == null) {
            throw new IllegalArgumentException("ISBN invalide : il faut 10 ou 13 chiffres");
        }
        String isbnNettoye = isbn.trim();
        if (!ISBN_CHIFFRES.matcher(isbnNettoye).matches()) {
            throw new IllegalArgumentException("ISBN invalide : il faut 10 ou 13 chiffres");
        }

        String titreNettoye = Validation.texteObligatoire(titre, "titre");
        String auteurNettoye = Validation.texteObligatoire(auteur, "auteur");

        if (categorie == null) {
            throw new IllegalArgumentException("La catégorie est obligatoire");
        }
        if (annee < 1450 || annee > 2100) {
            throw new IllegalArgumentException("Année invalide : " + annee);
        }
        if (exemplaires < 1) {
            throw new IllegalArgumentException("Il faut au moins 1 exemplaire");
        }

        this.isbn = isbnNettoye;
        this.titre = titreNettoye;
        this.auteur = auteurNettoye;
        this.categorie = categorie;
        this.annee = annee;
        this.exemplairesTotal = exemplaires;
        this.exemplairesDisponibles = exemplaires;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public int getAnnee() {
        return annee;
    }

    public int getExemplairesTotal() {
        return exemplairesTotal;
    }

    public int getExemplairesDisponibles() {
        return exemplairesDisponibles;
    }

    public boolean estDisponible() {
        return exemplairesDisponibles > 0;
    }

    public void emprunterExemplaire() {
        if (exemplairesDisponibles == 0) {
            throw new IllegalStateException("Aucun exemplaire disponible");
        }
        exemplairesDisponibles--;
    }

    public void rendreExemplaire() {
        if (exemplairesDisponibles == exemplairesTotal) {
           throw new  IllegalStateException("Tous les exemplaires sont déjà rendus");
        } exemplairesDisponibles++;
    }

    @Override
    public String toString() {
        return titre + " — " + auteur + " (" + exemplairesDisponibles + "/" + exemplairesTotal + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Livre livre = (Livre) o;
        return Objects.equals(isbn, livre.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }
}