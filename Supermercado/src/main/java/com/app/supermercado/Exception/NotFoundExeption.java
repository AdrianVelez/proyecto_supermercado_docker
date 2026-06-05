package com.app.supermercado.Exception;

public class NotFoundExeption extends RuntimeException {


    public NotFoundExeption(String message) {
        super(message);
    }

    public NotFoundExeption( Throwable cause) {
        super("No se encontro ", cause);
    }
}
