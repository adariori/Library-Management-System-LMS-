package com.lms.modele;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprunt {

    private final int id;
    private final String isbn;
    private final String adherentId;
    private LocalDate dateEmprunt;
    private LocalDate dateEcheance;
    private LocalDate dateRetour;
    private boolean renouvele;

    public Emprunt(int id, String isbn, String adherentId, LocalDate dateEmprunt, LocalDate dateEcheance) {
        if (id < 1) {
            throw new IllegalArgumentException("Identifiant d'emprunt invalide");
        }
        if (isbn == null || isbn.trim().isEmpty() || adherentId == null || adherentId.trim().isEmpty()) {
            throw new IllegalArgumentException("L'ISBN et l'adhérent sont obligatoires");
        }
        if (dateEmprunt == null || dateEcheance == null) {
            throw new IllegalArgumentException("Les dates sont obligatoires");
        }
        if (dateEcheance.isBefore(dateEmprunt)) {
            throw new IllegalArgumentException("L'échéance est avant l'emprunt");
        }

        this.id = id;
        this.isbn = isbn.trim();
        this.adherentId = adherentId.trim();
        this.dateEmprunt = dateEmprunt;
        this.dateEcheance = dateEcheance;
        this.dateRetour = null;
        this.renouvele = false;
    }

    public int getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAdherentId() {
        return adherentId;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }

    public boolean estRenouvele() {
        return renouvele;
    }

    public boolean estEnCours() {
        return dateRetour == null;
    }

    public int joursDeRetard(LocalDate reference) {
        if (reference == null) {
            throw new IllegalArgumentException("La date de référence est obligatoire");
        }
        long ecart = ChronoUnit.DAYS.between(dateEcheance, reference);
        if (ecart < 0) {
            return 0;
        }
        return (int) ecart;
    }

    public boolean estEnRetard(LocalDate aujourdhui) {
        if (aujourdhui == null) {
            throw new IllegalArgumentException("La date du jour est obligatoire");
        }
        return estEnCours() && aujourdhui.isAfter(dateEcheance);
    }

    public void cloturer(LocalDate date) {
        if (!estEnCours()) {
            throw new IllegalStateException("Emprunt déjà clôturé");
        }
        if (date == null) {
            throw new IllegalArgumentException("La date de retour est obligatoire");
        }
        if (date.isBefore(dateEmprunt)) {
            throw new IllegalArgumentException("Le retour ne peut pas précéder l'emprunt");
        }
        this.dateRetour = date;
    }

    public void renouveler(int jours) {
        if (!estEnCours()) {
            throw new IllegalStateException("Emprunt déjà clôturé");
        }
        if (renouvele) {
            throw new IllegalStateException("Emprunt déjà renouvelé");
        }
        if (jours < 1) {
            throw new IllegalArgumentException("Durée de prolongation invalide");
        }
        dateEcheance = dateEcheance.plusDays(jours);
        renouvele = true;
    }


}