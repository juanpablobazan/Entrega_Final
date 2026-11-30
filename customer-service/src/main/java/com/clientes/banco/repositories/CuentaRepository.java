package com.clientes.banco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.clientes.banco.entities.Cuenta;

// Spring Data genera las operaciones de base de datos para las cuentas.
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {
}
