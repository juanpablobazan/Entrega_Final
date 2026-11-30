package com.clientes.banco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

// Punto de inicio del servicio que administra los clientes.
@SpringBootApplication
@EnableFeignClients
public class ClientesApplication {

	public static void main(String[] args) {
		// Spring crea y configura la aplicación web.
		SpringApplication.run(ClientesApplication.class, args);
	}

}
