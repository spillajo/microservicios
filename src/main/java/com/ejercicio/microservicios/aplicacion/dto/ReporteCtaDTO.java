package com.ejercicio.microservicios.aplicacion.dto;

import com.ejercicio.microservicios.infraestructura.entidad.MovimientoEntidad;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ReporteCtaDTO {
    private BigDecimal saldoFinal = BigDecimal.ZERO;
    private BigDecimal totalDebitos = BigDecimal.ZERO;
    private BigDecimal totalCreditos = BigDecimal.ZERO;
    private List<MovimientoEntidad> movimientos = new ArrayList<>();

    public BigDecimal getSaldoFinal() {
        return saldoFinal;
    }

    public void setSaldoFinal(BigDecimal saldoFinal) {
        this.saldoFinal = saldoFinal;
    }

    public BigDecimal getTotalDebitos() {
        return totalDebitos;
    }

    public void setTotalDebitos(BigDecimal totalDebitos) {
        this.totalDebitos = totalDebitos;
    }

    public BigDecimal getTotalCreditos() {
        return totalCreditos;
    }

    public void setTotalCreditos(BigDecimal totalCreditos) {
        this.totalCreditos = totalCreditos;
    }

    public List<MovimientoEntidad> getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(List<MovimientoEntidad> movimientos) {
        this.movimientos = movimientos;
    }
}
