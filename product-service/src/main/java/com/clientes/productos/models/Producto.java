package com.clientes.productos.models;

// Modelo sencillo de un producto financiero asociado a un cliente.
public class Producto {
    private Long id;
    private Long clienteId;
    private String nombre;
    private String tipo;
    private Float saldo;

    public Producto() {
    }

    public Producto(Long id, Long clienteId, String nombre, String tipo, Float saldo) {
        this.id = id;
        this.clienteId = clienteId;
        this.nombre = nombre;
        this.tipo = tipo;
        this.saldo = saldo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Float getSaldo() {
        return saldo;
    }

    public void setSaldo(Float saldo) {
        this.saldo = saldo;
    }
}
