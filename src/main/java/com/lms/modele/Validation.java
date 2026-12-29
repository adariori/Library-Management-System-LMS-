package com.lms.modele;

public final class Validation {

    private Validation() {
    }

    public static String texteObligatoire(String valeur, String champ) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new IllegalArgumentException("Le champ " + champ + " ne peut pas être vide");
        } else if (valeur.contains(";")) {
            throw new IllegalArgumentException("Le champ " + champ + " ne peut pas contenir de point-virgule");
        }
        return valeur.trim();
    }

    public static boolean estUniquementChiffres(String texte) {
        if (texte == null || texte.trim().isEmpty()) {
            return false;
        }
        for (int i = 0; i < texte.length(); i++) {
            if (!Character.isDigit(texte.charAt(i))) {
                return false;
            }
        }
        return true;

    }

}
