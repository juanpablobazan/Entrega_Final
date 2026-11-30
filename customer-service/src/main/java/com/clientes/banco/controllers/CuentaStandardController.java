package com.clientes.banco.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.clientes.banco.entities.CuentaStandard;
import com.clientes.banco.services.CuentaStandardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/cuenta-standard")
@Tag(name = "Cuentas estándar", description = "Operaciones para administrar cuentas estándar")
// Expone las operaciones HTTP específicas de las cuentas estándar.
public class CuentaStandardController {
    private final CuentaStandardService cuentaStandardService;

    public CuentaStandardController(CuentaStandardService cuentaStandardService) {
        this.cuentaStandardService = cuentaStandardService;
    }

    @GetMapping
    @Operation(summary = "Listar cuentas estándar")
    public ResponseEntity<List<CuentaStandard>> listar() {
        return ResponseEntity.ok(cuentaStandardService.listar());
    }

    @PostMapping
    @Operation(summary = "Crear cuenta estándar")
    public ResponseEntity<CuentaStandard> createCuentaStandard(@RequestBody CuentaStandard cuentaStandard) {
        return ResponseEntity.ok(cuentaStandardService.save(cuentaStandard));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cuenta estándar por ID")
    public ResponseEntity<CuentaStandard> getCuentaStandardById(@PathVariable Long id) {
        return ResponseEntity.ok(cuentaStandardService.findById(id));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Editar cuenta estándar")
    public ResponseEntity<CuentaStandard> updateCuentaStandard(@PathVariable Long id, @RequestBody CuentaStandard cuentaStandard) {
        return ResponseEntity.ok(cuentaStandardService.update(id, cuentaStandard));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cuenta estándar")
    public ResponseEntity<Void> deleteCuentaStandard(@PathVariable Long id) {
        cuentaStandardService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}