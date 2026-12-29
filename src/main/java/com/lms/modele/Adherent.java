package com.lms.modele;

import java.time.LocalDate;

public class Adherent {

    private final String id;
    private final String nom;
    private final String email;
    private final TypeAdherent type;
    private final LocalDate dateInscription;
    private int amendesDues;

    public Adherent(String id, String nom, String email, TypeAdherent type, LocalDate dateInscription) {
        if (id == null || id.length() != 4 || id.charAt(0) != 'A') {
            throw new IllegalArgumentException("Identifiant invalide : " + id);
        }
        String suffixe = id.substring(1);
        for (int i = 0; i < suffixe.length(); i++) {
            char c = suffixe.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("Identifiant invalide : " + id);
            }
        }

        String nomValide = Validation.texteObligatoire(nom, "nom");
        if (nomValide.length() < 2 || nomValide.length() > 40) {
            throw new IllegalArgumentException("Le nom doit faire entre 2 et 40 caractères");
        }

        String emailNettoye = Validation.texteObligatoire(email, "e-mail");
        if (!emailValide(emailNettoye)) {
            throw new IllegalArgumentException("Adresse e-mail invalide : " + email);
        }

        if (type == null) {
            throw new IllegalArgumentException("Le type est obligatoire");
        }
        if (dateInscription == null) {
            throw new IllegalArgumentException("La date d'inscription est obligatoire");
        }

        this.id = id;
        this.nom = nomValide;
        this.email = emailNettoye;
        this.type = type;
        this.dateInscription = dateInscription;
        this.amendesDues = 0;
    }

    private static boolean emailValide(String email) {
        if (email == null) {
            return false;
        }
        int arobase = email.indexOf('@');
        if (arobase < 1) {
            return false;
        }
        if (email.indexOf('@', arobase + 1) != -1) {
            return false;
        }
        int point = email.lastIndexOf('.');
        return point > arobase + 1 && point < email.length() - 1;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public TypeAdherent getType() {
        return type;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public int getAmendesDues() {
        return amendesDues;
    }

    public boolean aDesAmendes() {
        return amendesDues > 0;
    }

    public void ajouterAmende(int centimes) {
        if (centimes <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        amendesDues += centimes;
    }

    public void payerAmende(int centimes) {
        if (centimes <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        if (centimes > amendesDues) {
            throw new IllegalArgumentException("Le montant dépasse les amendes dues");
        }
        amendesDues -= centimes;
    }

    @Override
    public String toString() {
        return id + " " + nom + " (" + type.getLibelle() + ")";
    }

}