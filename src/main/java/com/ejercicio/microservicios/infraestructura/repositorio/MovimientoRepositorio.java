package com.ejercicio.microservicios.infraestructura.repositorio;

import com.ejercicio.microservicios.infraestructura.entidad.MovimientoEntidad;
import io.quarkus.hibernate.orm.panache.kotlin.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class MovimientoRepositorio implements PanacheRepository <MovimientoEntidad> {

    public List<MovimientoEntidad> findByClienteAndFecha(Long clienteId, LocalDate desde, LocalDate hasta) {
        return find("cuenta.cliente.id = ?1 and fecha between ?2 and ?3", clienteId, desde.atStartOfDay(), hasta.plusDays(1).atStartOfDay()).list();
    }
}
