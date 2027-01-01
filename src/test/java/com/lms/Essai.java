package com.lms;
import com.lms.modele.Categorie;

import com.lms.modele.Adherent;
import com.lms.modele.CalculAmende;
import com.lms.modele.Emprunt;
import com.lms.modele.TypeAdherent;
import com.lms.service.HorlogeSysteme;
import com.lms.service.HorlogeTruquee;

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

        // === JALON 3 : CalculAmende ===
        verifier("calculer(0)", CalculAmende.calculer(0) == 0);
        verifier("calculer(1)", CalculAmende.calculer(1) == 50);
        verifier("calculer(5)", CalculAmende.calculer(5) == 250);
        verifier("calculer(10)", CalculAmende.calculer(10) == 500);
        verifier("calculer(39)", CalculAmende.calculer(39) == 1950);
        verifier("calculer(40)", CalculAmende.calculer(40) == 2000);
        verifier("calculer(41)", CalculAmende.calculer(41) == 2000);
        verifier("calculer(100)", CalculAmende.calculer(100) == 2000);
        verifierException("calculer(-1)", () -> CalculAmende.calculer(-1));

        // === JALON 3 : Emprunt ===
        Emprunt emprunt = new Emprunt(
                1,
                "9780132350884",
                "A001",
                LocalDate.of(2026, 1, 5),
                LocalDate.of(2026, 1, 26)
        );
        verifier("emprunt getId", emprunt.getId() == 1);
        verifier("emprunt getIsbn", "9780132350884".equals(emprunt.getIsbn()));
        verifier("emprunt getAdherentId", "A001".equals(emprunt.getAdherentId()));
        verifier("emprunt estEnCours initial", emprunt.estEnCours());
        verifier("emprunt dateRetour initial null", emprunt.getDateRetour() == null);
        verifier("emprunt estRenouvele initial", !emprunt.estRenouvele());

        verifier("joursDeRetard avant echeance", emprunt.joursDeRetard(LocalDate.of(2026, 1, 20)) == 0);
        verifier("joursDeRetard jour echeance", emprunt.joursDeRetard(LocalDate.of(2026, 1, 26)) == 0);
        verifier("joursDeRetard +5j", emprunt.joursDeRetard(LocalDate.of(2026, 1, 31)) == 5);
        verifier("estEnRetard jour echeance", !emprunt.estEnRetard(LocalDate.of(2026, 1, 26)));
        verifier("estEnRetard +1j", emprunt.estEnRetard(LocalDate.of(2026, 1, 27)));

        emprunt.cloturer(LocalDate.of(2026, 1, 27));
        verifier("apres cloture estEnCours", !emprunt.estEnCours());
        verifier("apres cloture estEnRetard", !emprunt.estEnRetard(LocalDate.of(2026, 2, 10)));
        verifierException("double cloture", () -> emprunt.cloturer(LocalDate.of(2026, 1, 28)));

        Emprunt empruntNeuf = new Emprunt(
                2,
                "9780134685991",
                "A001",
                LocalDate.of(2026, 1, 5),
                LocalDate.of(2026, 1, 26)
        );
        verifierException("cloture avant emprunt", () -> empruntNeuf.cloturer(LocalDate.of(2026, 1, 4)));

        Emprunt empruntRenouv = new Emprunt(
                3,
                "9780596007126",
                "A001",
                LocalDate.of(2026, 1, 5),
                LocalDate.of(2026, 1, 26)
        );
        empruntRenouv.renouveler(21);
        verifier("renouveler echeance", LocalDate.of(2026, 2, 16).equals(empruntRenouv.getDateEcheance()));
        verifier("renouveler estRenouvele", empruntRenouv.estRenouvele());
        verifierException("double renouveler", () -> empruntRenouv.renouveler(21));

        verifierException("echeance avant emprunt", () ->
                new Emprunt(4, "9780132350884", "A001", LocalDate.of(2026, 1, 5), LocalDate.of(2026, 1, 1))
        );

        // === JALON 3 : Horloge ===
        verifier("HorlogeSysteme aujourd'hui non null", new HorlogeSysteme().aujourdhui() != null);

        HorlogeTruquee h = new HorlogeTruquee(LocalDate.of(2026, 1, 5));
        verifier("HorlogeTruquee init", h.aujourdhui().equals(LocalDate.of(2026, 1, 5)));
        h.avancerDe(10);
        verifier("HorlogeTruquee +10j", h.aujourdhui().equals(LocalDate.of(2026, 1, 15)));
        h.fixer(LocalDate.of(2026, 3, 1));
        verifier("HorlogeTruquee fixer", h.aujourdhui().equals(LocalDate.of(2026, 3, 1)));
    }

    private static void verifier(String nomTest, boolean condition) {
        System.out.println((condition ? "[OK] " : "[KO] ") + nomTest);
    }

    private static void verifierException(String nomTest, Runnable action) {
        try {
            action.run();
            System.out.println("[KO] " + nomTest + " (aucune exception levée)");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("[OK] " + nomTest + " -> " + e.getMessage());
        }
    }

}
