package com.clientes.banco.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.clientes.banco.dto.ClienteProductosDTO;
import com.clientes.banco.dto.ClienteDTO;
import com.clientes.banco.entities.Usuario;
import com.clientes.banco.mappers.UsuarioMapper;
import com.clientes.banco.services.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuarios", description = "Operaciones para administrar clientes")
// Recibe las peticiones de clientes y delega el trabajo al servicio.
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;

    public UsuarioController(UsuarioService usuarioService, UsuarioMapper usuarioMapper) {
        this.usuarioService = usuarioService;
        this.usuarioMapper = usuarioMapper;
    }

    @GetMapping
    @Operation(summary = "Listar usuarios")
    public List<ClienteDTO> listar() {
        return usuarioService.listar().stream()
                .map(usuarioMapper::aClienteDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuario por ID")
    public ClienteDTO buscarUsuarioPorId(@PathVariable Long id) {
        return usuarioMapper.aClienteDTO(usuarioService.buscarUsuarioPorId(id));
    }

    @GetMapping("/{id}/productos")
    @Operation(summary = "Consultar un cliente y sus productos")
    public ClienteProductosDTO buscarClienteConProductos(@PathVariable Long id) {
        return usuarioService.buscarClienteConProductos(id);
    }

    @PostMapping("/guardar")
    @Operation(summary = "Crear usuario")
    public ClienteDTO guardarUsuario(@RequestBody ClienteDTO cliente) {
        Usuario usuario = usuarioService.guardarUsuario(usuarioMapper.aUsuario(cliente));
        return usuarioMapper.aClienteDTO(usuario);
    }

    @DeleteMapping("/eliminar/{id}")
    @Operation(summary = "Eliminar usuario")
    public void eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
    }

    @PutMapping("/editar/{id}")
    @Operation(summary = "Editar usuario")
    public ClienteDTO editarUsuario(@PathVariable Long id, @RequestBody ClienteDTO cliente) {
        Usuario usuario = usuarioService.editarUsuario(id, usuarioMapper.aUsuario(cliente));
        return usuarioMapper.aClienteDTO(usuario);
    }
}
