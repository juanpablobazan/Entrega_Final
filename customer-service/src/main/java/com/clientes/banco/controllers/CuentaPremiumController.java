package com.clientes.banco.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.clientes.banco.entities.CuentaPremium;
import com.clientes.banco.services.CuentaPremiumService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/api/cuenta-premium")
@Tag(name = "Cuentas premium", description = "Operaciones para administrar cuentas premium")
// Expone las operaciones HTTP específicas de las cuentas premium.
public class CuentaPremiumController {
    private final CuentaPremiumService cuentaPremiumService;

    public CuentaPremiumController(CuentaPremiumService cuentaPremiumService) {
        this.cuentaPremiumService = cuentaPremiumService;
    }

    @GetMapping
    @Operation(summary = "Listar cuentas premium")
    public ResponseEntity<List<CuentaPremium>> listar() {
        return ResponseEntity.ok(cuentaPremiumService.listar());
    }

    @PostMapping
    @Operation(summary = "Crear cuenta premium")
    public ResponseEntity<CuentaPremium> createCuentaPremium(@RequestBody CuentaPremium cuentaPremium) {
        return ResponseEntity.ok(cuentaPremiumService.save(cuentaPremium));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cuenta premium por ID")
    public ResponseEntity<CuentaPremium> getCuentaPremiumById(@PathVariable Long id) {
        return ResponseEntity.ok(cuentaPremiumService.findById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar cuenta premium")
    public ResponseEntity<CuentaPremium> updateCuentaPremium(@PathVariable Long id, @RequestBody CuentaPremium cuentaPremium) {
        return ResponseEntity.ok(cuentaPremiumService.update(id, cuentaPremium));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cuenta premium")
    public ResponseEntity<Void> deleteCuentaPremium(@PathVariable Long id) {
        cuentaPremiumService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}