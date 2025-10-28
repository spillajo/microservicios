package com.ejercicio.microservicios.aplicacion.servicio;

import com.ejercicio.microservicios.aplicacion.dto.ReporteCtaDTO;
import com.ejercicio.microservicios.infraestructura.entidad.CuentaEntidad;
import com.ejercicio.microservicios.infraestructura.entidad.MovimientoEntidad;
import com.ejercicio.microservicios.infraestructura.repositorio.CuentaRepositorio;
import com.ejercicio.microservicios.infraestructura.repositorio.MovimientoRepositorio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class MovimientoServicio {

    @Inject
    CuentaRepositorio cuentaRepositorio;

    @Inject
    MovimientoRepositorio moviemientoRepositorio;

    public List<MovimientoEntidad> obtenerMovimientos() {
        return moviemientoRepositorio.listAll();
    }

    @Transactional
    public MovimientoEntidad agregarMovimiento (Long idCuenta, String tipoMovimiento, BigDecimal valor) {
        CuentaEntidad cuentaEntidad = cuentaRepositorio.findById(idCuenta);

        MovimientoEntidad movimientoEntidad = new MovimientoEntidad();

        if (cuentaEntidad == null)
            throw new RuntimeException("No se encuentra la cuenta");

        BigDecimal saldoInicial = cuentaEntidad.getSaldoInicial();
        BigDecimal nuevoSaldo = BigDecimal.ZERO;

        if (tipoMovimiento.equalsIgnoreCase("D")) { ///  debido
            if (saldoInicial.compareTo(BigDecimal.ZERO) <= 0 || saldoInicial.compareTo(valor) < 0 )
                throw  new RuntimeException("Saldo no disponible");
            nuevoSaldo = saldoInicial.subtract(valor); ///// resta del saldo inicial
        } else if (tipoMovimiento.equalsIgnoreCase("C")) { ///// credito
            nuevoSaldo = saldoInicial.add(valor);       ///// suma al saldo inicial
        }

        ////// agregrar movimiento y actualizar saldo disponible
        movimientoEntidad.setCuenta(cuentaEntidad);
        movimientoEntidad.setFecha(LocalDateTime.now());
        movimientoEntidad.setTipoMovimiento(tipoMovimiento);
        movimientoEntidad.setValor(tipoMovimiento.equalsIgnoreCase("D") ? valor.negate() : valor);
        movimientoEntidad.setSaldoDisponible(nuevoSaldo);

        cuentaEntidad.setSaldoInicial(nuevoSaldo);

        cuentaRepositorio.persist(cuentaEntidad);

        moviemientoRepositorio.persist(movimientoEntidad);

        return movimientoEntidad;
    }

    // Reporte
    public Map<String, ReporteCtaDTO> obtenerReporte(Long clienteId, LocalDate desde, LocalDate hasta) {
        List<MovimientoEntidad> moviemientos = moviemientoRepositorio.findByClienteAndFecha(clienteId, desde, hasta);

        Map<String, ReporteCtaDTO> reporte = new HashMap<>();

        for (MovimientoEntidad m : moviemientos){
            String numeroCta = m.getCuenta().getNumeroCuenta();
            reporte.putIfAbsent(numeroCta, new  ReporteCtaDTO());

            ReporteCtaDTO reporteCtaDTO = reporte.get(numeroCta);
            reporteCtaDTO.getMovimientos().add(m);

            if ("C".equalsIgnoreCase(m.getTipoMovimiento())) {
                reporteCtaDTO.setTotalCreditos(reporteCtaDTO.getTotalCreditos().add(m.getValor()));
            } else {
                reporteCtaDTO.setTotalDebitos(reporteCtaDTO.getTotalDebitos().add(m.getValor().abs()));
            }

            reporteCtaDTO.setSaldoFinal(m.getSaldoDisponible());
        }

        return reporte;
    }
}
