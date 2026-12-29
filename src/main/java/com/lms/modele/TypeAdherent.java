package com.lms.modele;

public enum TypeAdherent {
    ETUDIANT("Étudiant", 3, 21),
    ENSEIGNANT("Enseignant", 5, 30),
    PUBLIC("Public", 2, 14);

    private final String libelle;
    private final int limiteEmprunts;
    private final int dureeEmpruntJours;

    TypeAdherent(String libelle, int limiteEmprunts, int dureeEmpruntJours) {
        this.libelle = libelle;
        this.limiteEmprunts = limiteEmprunts;
        this.dureeEmpruntJours = dureeEmpruntJours;
    }


    public String getLibelle() {
        return libelle;
    }

    public int getLimiteEmprunts() {
        return limiteEmprunts;
    }

    public int getDureeEmpruntJours() {
        return dureeEmpruntJours;
    }

}
