package com.lms.modele;

public enum Categorie {
    ROMAN("Roman"),
    SCIENCE("Science"),
    HISTOIRE("Histoire"),
    INFORMATIQUE("Informatique"),
    JEUNESSE("Jeunesse");

    private final String libelle;

    Categorie(String libelle) {
            this.libelle = libelle;
    }

    public String getLibelle() {
            return libelle;
    }

}
