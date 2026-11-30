package com.clientes.banco.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.clientes.banco.entities.Cuenta;
import com.clientes.banco.services.CuentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/cuenta")
@Tag(name = "Cuentas", description = "Operaciones para administrar cuentas")
// Expone las operaciones HTTP para las cuentas generales.
public class CuentaController {
    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GetMapping("/cuentas")
    @Operation(summary = "Listar cuentas")
    public List<Cuenta> listar() {
        return cuentaService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cuenta por ID")
    public Cuenta buscarCuentaPorId(@PathVariable Long id) {
        return cuentaService.buscarCuentaPorId(id);
    }

    @PostMapping
    @Operation(summary = "Crear cuenta")
    public Cuenta guardarCuenta(@RequestBody Cuenta cuenta) {
        return cuentaService.guardarCuenta(cuenta);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cuenta")
    public void eliminarCuenta(@PathVariable Long id) {
        cuentaService.eliminarCuenta(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar cuenta")
    public Cuenta editarCuenta(@PathVariable Long id, @RequestBody Cuenta cuenta) {
        return cuentaService.editarCuenta(id, cuenta);
    }
}