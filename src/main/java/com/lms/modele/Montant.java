package com.lms.modele;

public final class Montant {

    private Montant() {
    }

    public static String formater(int centimes) {
        if (centimes < 0) {
            throw new IllegalArgumentException("Montant négatif");
        }
        return String.format("%d,%02d €", centimes / 100, centimes % 100);
    }

}


