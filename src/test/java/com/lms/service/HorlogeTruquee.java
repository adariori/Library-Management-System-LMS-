package com.lms.service;

import java.time.LocalDate;

public class HorlogeTruquee implements Horloge {

    private LocalDate date;

    public HorlogeTruquee(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("La date initiale est obligatoire");
        }
        this.date = date;
    }

    public void fixer(LocalDate d) {
        if (d == null) {
            throw new IllegalArgumentException("La date est obligatoire");
        }
        this.date = d;
    }

    public void avancerDe(int jours) {
        this.date = this.date.plusDays(jours);
    }

    @Override
    public LocalDate aujourdhui() {
        return date;
    }
}