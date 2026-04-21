package com.eafonasyev.weather.exception;

import java.time.LocalDate;

public class DuplicateDateException extends RuntimeException {

    public DuplicateDateException(LocalDate date) {
        super("Запись на дату " + date + " уже существует");
    }
}