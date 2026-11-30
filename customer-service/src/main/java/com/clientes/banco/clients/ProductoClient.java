package com.clientes.banco.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.clientes.banco.dto.ProductoDTO;

// Feign encuentra product-service en Eureka y llama su API REST.
@FeignClient(name = "product-service")
public interface ProductoClient {

    @GetMapping("/productos/cliente/{clienteId}")
    List<ProductoDTO> listarPorCliente(@PathVariable("clienteId") Long clienteId);
}
