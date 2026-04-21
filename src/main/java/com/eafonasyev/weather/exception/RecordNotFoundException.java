package com.eafonasyev.weather.exception;

public class RecordNotFoundException extends RuntimeException {
    public RecordNotFoundException(Long id) {
        super("Запись с id=" + id + " не найдена");
    }

    public RecordNotFoundException(String context) {
        super("Запись не найдена: " + context);
    }
}
