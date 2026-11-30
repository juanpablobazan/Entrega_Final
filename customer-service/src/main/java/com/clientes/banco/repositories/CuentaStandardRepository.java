package com.clientes.banco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.clientes.banco.entities.CuentaStandard;

// Repositorio para buscar y guardar cuentas estándar.
public interface CuentaStandardRepository extends JpaRepository<CuentaStandard, Long> {
}
