package com.clientes.productos.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.clientes.productos.exceptions.RecursoNoEncontradoException;

class ProductoServiceTest {

    @Test
    void listarPorClienteDevuelveSoloSusProductos() {
        ProductoService servicio = new ProductoService();

        assertEquals(2, servicio.listarPorCliente(1L).size());
        assertEquals(1L, servicio.listarPorCliente(1L).get(0).getClienteId());
    }

    @Test
    void buscarProductoInexistenteDevuelveError() {
        ProductoService servicio = new ProductoService();

        assertThrows(RecursoNoEncontradoException.class, () -> servicio.buscarPorId(99L));
    }
}
