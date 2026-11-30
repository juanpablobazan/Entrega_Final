package com.clientes.productos.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.clientes.productos.exceptions.RecursoNoEncontradoException;
import com.clientes.productos.models.Producto;

// Mantiene productos de ejemplo en memoria para que el proyecto se pueda probar sin otra base de datos.
@Service
public class ProductoService {
    private final ConcurrentHashMap<Long, Producto> productos = new ConcurrentHashMap<>();
    private final AtomicLong siguienteId = new AtomicLong(4);

    public ProductoService() {
        productos.put(1L, new Producto(1L, 1L, "Caja de ahorro", "CUENTA", 1500.0f));
        productos.put(2L, new Producto(2L, 1L, "Tarjeta clásica", "TARJETA", 0.0f));
        productos.put(3L, new Producto(3L, 2L, "Plazo fijo", "INVERSION", 5000.0f));
    }

    public List<Producto> listar() {
        return new ArrayList<>(productos.values());
    }

    public List<Producto> listarPorCliente(Long clienteId) {
        return productos.values().stream()
                .filter(producto -> Objects.equals(producto.getClienteId(), clienteId))
                .toList();
    }

    public Producto buscarPorId(Long id) {
        Producto producto = productos.get(id);
        if (producto == null) {
            throw new RecursoNoEncontradoException("No existe el producto con id " + id);
        }
        return producto;
    }

    public Producto guardar(Producto producto) {
        long id = siguienteId.getAndIncrement();
        producto.setId(id);
        productos.put(id, producto);
        return producto;
    }

    public Producto actualizar(Long id, Producto producto) {
        buscarPorId(id);
        producto.setId(id);
        productos.put(id, producto);
        return producto;
    }

    public void eliminar(Long id) {
        buscarPorId(id);
        productos.remove(id);
    }
}
