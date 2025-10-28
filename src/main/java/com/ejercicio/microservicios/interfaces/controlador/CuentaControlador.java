package com.ejercicio.microservicios.interfaces.controlador;

import com.ejercicio.microservicios.infraestructura.entidad.CuentaEntidad;
import com.ejercicio.microservicios.aplicacion.servicio.CuentaServicio;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaControlador {

    private final CuentaServicio cuentaServicio;

    public CuentaControlador(CuentaServicio cuentaServicio) {
        this.cuentaServicio = cuentaServicio;
    }

    @POST
    public Response crearCuenta(CuentaEntidad cuenta) {
        cuentaServicio.agregarCuenta(cuenta);
        return Response.status(Response.Status.CREATED).entity(cuenta).build();
    }

    @GET
    public List<CuentaEntidad> obtenerCuentas() {
        return cuentaServicio.obtenerCuentas();
    }

    @GET
    @Path("/{id}")
    public CuentaEntidad obtenerCuentaPorId(@PathParam("id") Long id) {
        return cuentaServicio.obtenerPorId(id);
    }
}
