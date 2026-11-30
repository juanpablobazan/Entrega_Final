package com.clientes.banco.services;

import java.util.List;

import org.springframework.dao.DataAccessException;
import com.clientes.banco.entities.Cuenta;
import com.clientes.banco.exceptions.ErrorBaseDatosException;
import com.clientes.banco.exceptions.RecursoNoEncontradoException;
import com.clientes.banco.repositories.CuentaRepository;
import org.springframework.stereotype.Service;

@Service
// Contiene las operaciones principales de las cuentas generales.
public class CuentaService{
    private final CuentaRepository cuentaRepository;

    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public List<Cuenta> listar() {
        try {
            return cuentaRepository.findAll();
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudieron listar las cuentas", e);
        }
    }

    public Cuenta buscarCuentaPorId(Long id) {
        try {
            return cuentaRepository.findById(id)
                    .orElseThrow(() -> new RecursoNoEncontradoException("No existe la cuenta con id " + id));
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo buscar la cuenta", e);
        }
    }

    public Cuenta guardarCuenta(Cuenta cuenta) {
        try {
            return cuentaRepository.save(cuenta);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo guardar la cuenta", e);
        }
    }

    public void eliminarCuenta(Long id) {
        buscarCuentaPorId(id);
        try {
            cuentaRepository.deleteById(id);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo eliminar la cuenta", e);
        }
    }

    public Cuenta editarCuenta(Long id, Cuenta cuenta) {
        buscarCuentaPorId(id);
        cuenta.setId(id);
        return guardarCuenta(cuenta);
    }
}