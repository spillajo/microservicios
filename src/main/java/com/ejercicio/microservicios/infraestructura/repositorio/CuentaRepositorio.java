package com.ejercicio.microservicios.infraestructura.repositorio;

import com.ejercicio.microservicios.infraestructura.entidad.CuentaEntidad;
import io.quarkus.hibernate.orm.panache.kotlin.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CuentaRepositorio implements PanacheRepository<CuentaEntidad> {
}
