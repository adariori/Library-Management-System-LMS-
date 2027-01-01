package com.lms.modele;

public final class CalculAmende {

    private CalculAmende() {
    }

    public static final int TARIF_JOUR_CENTIMES = 50;
    public static final int PLAFOND_CENTIMES = 2000;

    public static int calculer(int joursDeRetard) {
        if (joursDeRetard < 0) {
            throw new IllegalArgumentException("Le retard ne peut pas être négatif");
        }
        long brut = (long) joursDeRetard * TARIF_JOUR_CENTIMES;
        return (int) Math.min(brut, PLAFOND_CENTIMES);
    }

}
