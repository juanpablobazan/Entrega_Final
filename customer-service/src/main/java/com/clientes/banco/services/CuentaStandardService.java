package com.clientes.banco.services;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.clientes.banco.entities.CuentaStandard;
import com.clientes.banco.exceptions.ErrorBaseDatosException;
import com.clientes.banco.exceptions.RecursoNoEncontradoException;
import com.clientes.banco.repositories.CuentaStandardRepository;

@Service
// Contiene las operaciones principales de las cuentas estándar.
public class CuentaStandardService {
    private final CuentaStandardRepository cuentaStandardRepository;

    public CuentaStandardService(CuentaStandardRepository cuentaStandardRepository) {
        this.cuentaStandardRepository = cuentaStandardRepository;
    }

    public List<CuentaStandard> listar() {
        try {
            return cuentaStandardRepository.findAll();
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudieron listar las cuentas estándar", e);
        }
    }

    public CuentaStandard save(CuentaStandard cuentaStandard) {
        try {
            return cuentaStandardRepository.save(cuentaStandard);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo guardar la cuenta estándar", e);
        }
    }

    public CuentaStandard findById(Long id) {
        try {
            return cuentaStandardRepository.findById(id)
                    .orElseThrow(() -> new RecursoNoEncontradoException("No existe la cuenta estándar con id " + id));
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo buscar la cuenta estándar", e);
        }
    }

    public void deleteById(Long id) {
        findById(id);
        try {
            cuentaStandardRepository.deleteById(id);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo eliminar la cuenta estándar", e);
        }
    }

    public CuentaStandard update(Long id, CuentaStandard cuentaStandard) {
        findById(id);
        cuentaStandard.setId(id);
        return save(cuentaStandard);
    }
}