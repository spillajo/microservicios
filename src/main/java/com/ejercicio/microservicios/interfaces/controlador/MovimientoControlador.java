package com.ejercicio.microservicios.interfaces.controlador;

import com.ejercicio.microservicios.aplicacion.dto.ReporteCtaDTO;
import com.ejercicio.microservicios.aplicacion.servicio.MovimientoServicio;
import com.ejercicio.microservicios.infraestructura.entidad.MovimientoEntidad;
import jakarta.inject.Inject;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jdk.dynalink.linker.LinkerServices;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Path("/movimientos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MovimientoControlador {

    @Inject
    MovimientoServicio movimientoServicio;

    @GET
    public List<MovimientoEntidad> obtenerMovimiento() {
        return movimientoServicio.obtenerMovimientos();
    }

    @POST
    public Response crearMovimiento(@QueryParam("cuentaId") Long cuentaId,
                                    @QueryParam("tipo") String tipo,
                                    @QueryParam("valor") BigDecimal valor) {
        try {
            MovimientoEntidad movimiento = movimientoServicio.agregarMovimiento(cuentaId, tipo, valor);
            return Response.ok(movimiento).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(Map.of("mensaje", e.getMessage())).build();
        }
    }


    @GET
    @Path("/reportes")
    @Produces(MediaType.APPLICATION_JSON)
    public Response reporteSimple(@QueryParam("clienteId") Long clienteId,
                                  @QueryParam("desde") String desdeStr,
                                  @QueryParam("hasta") String hastaStr) {
        try {
            LocalDate desde = LocalDate.parse(desdeStr);
            LocalDate hasta = LocalDate.parse(hastaStr);

            Map<String, ReporteCtaDTO> reporte = movimientoServicio.obtenerReporte(clienteId, desde, hasta);
            return Response.ok(reporte).build();

        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("mensaje", e.getMessage()))
                    .build();
        }
    }
}
