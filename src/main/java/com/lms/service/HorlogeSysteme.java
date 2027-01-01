package com.lms.service;

import java.time.LocalDate;

public class HorlogeSysteme implements Horloge {

    @Override
    public LocalDate aujourdhui() {
        return LocalDate.now();
    }
}
