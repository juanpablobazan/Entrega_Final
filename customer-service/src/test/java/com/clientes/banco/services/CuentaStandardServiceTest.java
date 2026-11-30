package com.clientes.banco.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.clientes.banco.entities.CuentaStandard;
import com.clientes.banco.repositories.CuentaStandardRepository;

class CuentaStandardServiceTest {

    private CuentaStandardRepository cuentaStandardRepository;
    private CuentaStandardService cuentaStandardService;

    @BeforeEach
    void setUp() {
        cuentaStandardRepository = mock(CuentaStandardRepository.class);
        cuentaStandardService = new CuentaStandardService(cuentaStandardRepository);
    }

    @Test
    void actualizarCuentaConservaElIdDeLaRuta() {
        when(cuentaStandardRepository.findById(2L)).thenReturn(Optional.of(new CuentaStandard()));
        when(cuentaStandardRepository.save(any(CuentaStandard.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));
        CuentaStandard cuenta = new CuentaStandard();

        CuentaStandard resultado = cuentaStandardService.update(2L, cuenta);

        assertEquals(2L, resultado.getId());
    }
}
