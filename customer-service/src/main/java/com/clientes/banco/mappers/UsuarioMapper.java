package com.clientes.banco.mappers;

import org.springframework.stereotype.Component;

import com.clientes.banco.dto.ClienteProductosDTO;
import com.clientes.banco.dto.ClienteDTO;
import com.clientes.banco.entities.Usuario;

// Copia los datos de la entidad a una respuesta que no expone la entidad JPA.
@Component
public class UsuarioMapper {

    public Usuario aUsuario(ClienteDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setDni(dto.getDni());
        usuario.setEmail(dto.getEmail());
        usuario.setSaldo(dto.getSaldo());
        return usuario;
    }

    public ClienteDTO aClienteDTO(Usuario usuario) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setApellido(usuario.getApellido());
        dto.setDni(usuario.getDni());
        dto.setEmail(usuario.getEmail());
        dto.setSaldo(usuario.getSaldo());
        return dto;
    }

    public ClienteProductosDTO aClienteProductosDTO(Usuario usuario) {
        ClienteProductosDTO dto = new ClienteProductosDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setApellido(usuario.getApellido());
        dto.setDni(usuario.getDni());
        dto.setEmail(usuario.getEmail());
        dto.setSaldo(usuario.getSaldo());
        return dto;
    }
}
