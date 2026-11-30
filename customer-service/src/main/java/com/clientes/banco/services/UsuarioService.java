package com.clientes.banco.services;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.clientes.banco.entities.Usuario;
import com.clientes.banco.clients.ProductoClient;
import com.clientes.banco.dto.ClienteProductosDTO;
import com.clientes.banco.exceptions.ErrorBaseDatosException;
import com.clientes.banco.exceptions.RecursoNoEncontradoException;
import com.clientes.banco.mappers.UsuarioMapper;
import com.clientes.banco.repositories.UsuarioRepository;

@Service
// Contiene las operaciones de clientes y la consulta de productos remotos.
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ProductoClient productoClient;
    private final UsuarioMapper usuarioMapper;

    public UsuarioService(UsuarioRepository usuarioRepository, ProductoClient productoClient,
            UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.productoClient = productoClient;
        this.usuarioMapper = usuarioMapper;
    }

    public List<Usuario> listar() {
        try {
            return usuarioRepository.findAll();
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudieron listar los usuarios", e);
        }
    }

    public Usuario buscarUsuarioPorId(Long id) {
        try {
            return usuarioRepository.findById(id)
                    .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario con id " + id));
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo buscar el usuario", e);
        }
    }

    public Usuario guardarUsuario(Usuario usuario) {
        try {
            return usuarioRepository.save(usuario);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo guardar el usuario", e);
        }
    }
    
    public void eliminarUsuario(Long id) {
        buscarUsuarioPorId(id);
        try {
            usuarioRepository.deleteById(id);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo eliminar el usuario", e);
        }
    }

    public Usuario editarUsuario(Long id, Usuario usuario) {
        buscarUsuarioPorId(id);
        usuario.setId(id);
        return guardarUsuario(usuario);
    }

    // Busca al cliente localmente y pide sus productos al otro microservicio.
    public ClienteProductosDTO buscarClienteConProductos(Long id) {
        Usuario usuario = buscarUsuarioPorId(id);
        ClienteProductosDTO respuesta = usuarioMapper.aClienteProductosDTO(usuario);
        respuesta.setProductos(productoClient.listarPorCliente(id));
        return respuesta;
    }
}
