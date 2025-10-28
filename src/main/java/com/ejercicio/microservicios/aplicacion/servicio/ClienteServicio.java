package com.ejercicio.microservicios.aplicacion.servicio;

import com.ejercicio.microservicios.infraestructura.entidad.ClienteEntidad;
import com.ejercicio.microservicios.infraestructura.repositorio.ClienteRepositorio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class ClienteServicio {

    @Inject
    ClienteRepositorio clienteRepositorio;

    // listar todos los clientes
    public List<ClienteEntidad> obtenerClientes() {
        return clienteRepositorio.listAll();
    }

    @Transactional
    // añadir un nuevo cliente
    public ClienteEntidad agregarCliente(ClienteEntidad clienteEntidad) {
        clienteRepositorio.persist(clienteEntidad);
        return clienteEntidad;
    }
}
