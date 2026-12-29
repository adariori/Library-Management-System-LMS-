package com.lms;
import com.lms.modele.Categorie;

import com.lms.modele.Adherent;
import com.lms.modele.TypeAdherent;

import java.time.LocalDate;

public class Essai {

    public static void main(String[] args) {
        // 1. Adhérent de référence
        Adherent zoe = new Adherent(
                "A001",
                "Zoé",
                "zoe@mail.com",
                TypeAdherent.ETUDIANT,
                LocalDate.of(2026, 1, 5)
        );
        verifier("getNom()", "Zoé".equals(zoe.getNom()));
        verifier("getAmendesDues() initial", zoe.getAmendesDues() == 0);
        verifier("aDesAmendes() initial", !zoe.aDesAmendes());

        // 2. toString()
        System.out.println(zoe); // A001 Zoé (Étudiant)
        verifier("toString()", "A001 Zoé (Étudiant)".equals(zoe.toString()));

        // 3. IDs invalides
        for (String idInvalide : new String[]{"A12", "B001", "A12X"}) {
            verifierException("id invalide " + idInvalide, () ->
                    new Adherent(idInvalide, "Zoé", "zoe@mail.com", TypeAdherent.ETUDIANT, LocalDate.of(2026, 1, 5))
            );
        }

        // 4. E-mails invalides
        String[] emailsInvalides = {
                "zoe.mail.com",
                "zoe@mail",
                "@mail.com",
                "zoe@.com",
                "zoe@mail.",
                "a@b@c.com"
        };
        for (String email : emailsInvalides) {
            verifierException("email invalide " + email, () ->
                    new Adherent("A001", "Zoé", email, TypeAdherent.ETUDIANT, LocalDate.of(2026, 1, 5))
            );
        }

        // 5. Noms invalides
        verifierException("nom trop court", () ->
                new Adherent("A001", "Z", "zoe@mail.com", TypeAdherent.ETUDIANT, LocalDate.of(2026, 1, 5))
        );
        verifierException("nom trop long", () ->
                new Adherent("A001", "x".repeat(41), "zoe@mail.com", TypeAdherent.ETUDIANT, LocalDate.of(2026, 1, 5))
        );

        // 6. Amendes
        zoe.ajouterAmende(250);
        verifier("ajouterAmende(250)", zoe.getAmendesDues() == 250);

        zoe.payerAmende(100);
        verifier("payerAmende(100)", zoe.getAmendesDues() == 150);

        verifierException("payerAmende(500)", () -> zoe.payerAmende(500));
        verifierException("ajouterAmende(0)", () -> zoe.ajouterAmende(0));

        zoe.payerAmende(150);
        verifier("payerAmende(150) -> plus d'amendes", !zoe.aDesAmendes());
    }

    private static void verifier(String nomTest, boolean condition) {
        System.out.println((condition ? "[OK] " : "[KO] ") + nomTest);
    }

    private static void verifierException(String nomTest, Runnable action) {
        try {
            action.run();
            System.out.println("[KO] " + nomTest + " (aucune exception levée)");
        } catch (IllegalArgumentException e) {
            System.out.println("[OK] " + nomTest + " -> " + e.getMessage());
        }
    }

}
