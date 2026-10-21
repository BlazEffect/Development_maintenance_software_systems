package com.blazeffect.persons.excapltion;

public class DAOException  extends Exception {

    // Конструктор без параметров
    public DAOException() {
        super();
    }

    // Конструктор с сообщением
    public DAOException(String message) {
        super(message);
    }

    // Конструктор с сообщением и причиной (исходным исключением)
    public DAOException(String message, Throwable cause) {
        super(message, cause);
    }

    // Конструктор с причиной
    public DAOException(Throwable cause) {
        super(cause);
    }
}

