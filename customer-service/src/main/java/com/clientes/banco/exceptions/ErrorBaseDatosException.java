package com.clientes.banco.exceptions;

// Excepción propia para explicar que una operación de base de datos falló.
public class ErrorBaseDatosException extends RuntimeException {

    public ErrorBaseDatosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
