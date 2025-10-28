package com.ejercicio.microservicios.infraestructura.repositorio;


import com.ejercicio.microservicios.infraestructura.entidad.ClienteEntidad;
import io.quarkus.hibernate.orm.panache.kotlin.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClienteRepositorio implements PanacheRepository <ClienteEntidad> {
    // metodos personalizados
}
