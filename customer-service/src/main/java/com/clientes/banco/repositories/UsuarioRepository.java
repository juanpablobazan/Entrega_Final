package com.clientes.banco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clientes.banco.entities.Usuario;

// Spring Data genera las operaciones de base de datos para los clientes.
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
