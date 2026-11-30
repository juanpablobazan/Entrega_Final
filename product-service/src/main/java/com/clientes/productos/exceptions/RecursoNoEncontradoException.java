package com.clientes.productos.exceptions;

// Se usa cuando se pide un producto que no está en la lista.
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
