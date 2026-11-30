package com.clientes.banco.services;

import java.util.List;

import org.springframework.dao.DataAccessException;
import com.clientes.banco.entities.CuentaPremium;
import com.clientes.banco.repositories.CuentaPremiumRepository;
import com.clientes.banco.exceptions.ErrorBaseDatosException;
import com.clientes.banco.exceptions.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

@Service
// Contiene las operaciones principales de las cuentas premium.
public class CuentaPremiumService {
    private final CuentaPremiumRepository cuentaPremiumRepository;

    public CuentaPremiumService(CuentaPremiumRepository cuentaPremiumRepository) {
        this.cuentaPremiumRepository = cuentaPremiumRepository;
    }

    public List<CuentaPremium> listar() {
        try {
            return cuentaPremiumRepository.findAll();
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudieron listar las cuentas premium", e);
        }
    }

    public CuentaPremium save(CuentaPremium cuentaPremium) {
        try {
            return cuentaPremiumRepository.save(cuentaPremium);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo guardar la cuenta premium", e);
        }
    }

    public CuentaPremium findById(Long id) {
        try {
            return cuentaPremiumRepository.findById(id)
                    .orElseThrow(() -> new RecursoNoEncontradoException("No existe la cuenta premium con id " + id));
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo buscar la cuenta premium", e);
        }
    }

    public void deleteById(Long id) {
        findById(id);
        try {
            cuentaPremiumRepository.deleteById(id);
        } catch (DataAccessException e) {
            throw new ErrorBaseDatosException("No se pudo eliminar la cuenta premium", e);
        }
    }

    public CuentaPremium update(Long id, CuentaPremium cuentaPremium) {
        findById(id);
        cuentaPremium.setId(id);
        return save(cuentaPremium);
    }
}