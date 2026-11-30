package com.clientes.banco.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;

import com.clientes.banco.entities.Usuario;
import com.clientes.banco.exceptions.ErrorBaseDatosException;
import com.clientes.banco.exceptions.RecursoNoEncontradoException;
import com.clientes.banco.repositories.UsuarioRepository;
import com.clientes.banco.clients.ProductoClient;
import com.clientes.banco.dto.ClienteDTO;
import com.clientes.banco.dto.ProductoDTO;
import com.clientes.banco.mappers.UsuarioMapper;

class UsuarioServiceTest {

    private UsuarioRepository usuarioRepository;
    private ProductoClient productoClient;
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        usuarioRepository = mock(UsuarioRepository.class);
        productoClient = mock(ProductoClient.class);
        usuarioService = new UsuarioService(usuarioRepository, productoClient, new UsuarioMapper());
    }

    @Test
    void listarDevuelveLosUsuariosDelRepositorio() {
        List<Usuario> usuarios = List.of(new Usuario(1L, "Ana", "Lopez", "12345678"));
        when(usuarioRepository.findAll()).thenReturn(usuarios);

        assertEquals(usuarios, usuarioService.listar());
    }

    @Test
    void buscarUsuarioInexistenteLanzaExcepcion() {
        when(usuarioRepository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(RecursoNoEncontradoException.class, () -> usuarioService.buscarUsuarioPorId(10L));
    }

    @Test
    void editarUsuarioUsaElIdDeLaRuta() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(new Usuario()));
        when(usuarioRepository.save(any(Usuario.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));
        Usuario usuario = new Usuario(null, "Ana", "Lopez", "12345678");

        Usuario resultado = usuarioService.editarUsuario(1L, usuario);

        assertEquals(1L, resultado.getId());
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void buscarClienteConProductosConsultaElServicioDeProductos() {
        Usuario usuario = new Usuario(1L, "Ana", "Lopez", "12345678");
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        ProductoDTO producto = new ProductoDTO();
        producto.setClienteId(1L);
        when(productoClient.listarPorCliente(1L)).thenReturn(List.of(producto));

        var resultado = usuarioService.buscarClienteConProductos(1L);

        assertEquals(1L, resultado.getId());
        assertEquals(1, resultado.getProductos().size());
        verify(productoClient).listarPorCliente(1L);
    }

    @Test
    void mapperConvierteDatosEntreClienteYDto() {
        UsuarioMapper mapper = new UsuarioMapper();
        ClienteDTO entrada = new ClienteDTO();
        entrada.setNombre("Ana");
        entrada.setEmail("ana@example.com");
        entrada.setSaldo(25.0f);

        Usuario usuario = mapper.aUsuario(entrada);
        ClienteDTO salida = mapper.aClienteDTO(usuario);

        assertEquals("Ana", salida.getNombre());
        assertEquals("ana@example.com", usuario.getEmail());
        assertEquals(25.0f, salida.getSaldo());
    }

    @Test
    void errorDelRepositorioSeConvierteEnExcepcionPropia() {
        when(usuarioRepository.findAll()).thenThrow(new DataAccessResourceFailureException("Error de conexión"));

        assertThrows(ErrorBaseDatosException.class, () -> usuarioService.listar());
    }
}
