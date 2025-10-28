package com.ejercicio.microservicios.aplicacion.servicio;

import com.ejercicio.microservicios.infraestructura.entidad.CuentaEntidad;
import com.ejercicio.microservicios.infraestructura.repositorio.CuentaRepositorio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class CuentaServicio {

    @Inject
    CuentaRepositorio cuentaRepositorio;

    @Transactional
    // añadir cuentas
    public CuentaEntidad agregarCuenta (CuentaEntidad cuenta) {
        cuentaRepositorio.persist(cuenta);
        return cuenta;
    }
    public List<CuentaEntidad> obtenerCuentas() {
        return cuentaRepositorio.listAll();
    }

    public CuentaEntidad obtenerPorId(Long id) {
        return cuentaRepositorio.findById(id);
    }

}
