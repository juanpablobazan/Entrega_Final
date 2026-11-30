package com.clientes.banco.exceptions;

// Indica que el cliente o la cuenta que se solicitó no existe.
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
