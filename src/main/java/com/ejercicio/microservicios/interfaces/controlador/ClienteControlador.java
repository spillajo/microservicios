package com.ejercicio.microservicios.interfaces.controlador;

import com.ejercicio.microservicios.aplicacion.servicio.ClienteServicio;
import com.ejercicio.microservicios.infraestructura.entidad.ClienteEntidad;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteControlador {

    @Inject
    ClienteServicio clienteServicio;

    @GET
    public List<ClienteEntidad> obtenerClientes() {
        return  clienteServicio.obtenerClientes();
    }

    @POST
    public ClienteEntidad agregarCliente(ClienteEntidad clienteEntidad) {
        return clienteServicio.agregarCliente(clienteEntidad);
    }
}
