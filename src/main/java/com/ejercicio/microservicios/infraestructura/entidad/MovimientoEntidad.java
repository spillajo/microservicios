package com.ejercicio.microservicios.infraestructura.entidad;

import io.quarkus.hibernate.orm.panache.kotlin.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Clase que representa la tabla movimiento
 * */

@Entity
@Table(name = "movimiento")
public class MovimientoEntidad extends PanacheEntity {
    public LocalDateTime fecha;

    @Column(name = "tipo_movimiento")
    public String tipoMovimiento;

    public BigDecimal valor;

    @Column(name = "saldo_disponible")
    public BigDecimal saldoDisponible;

    @ManyToOne
    @JoinColumn(name = "cuenta_id")
    public CuentaEntidad cuenta;

   // getters y setters

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public void setTipoMovimiento(String tipoMovimiento) {
        this.tipoMovimiento = tipoMovimiento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public BigDecimal getSaldoDisponible() {
        return saldoDisponible;
    }

    public void setSaldoDisponible(BigDecimal saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    public CuentaEntidad getCuenta() {
        return cuenta;
    }

    public void setCuenta(CuentaEntidad cuenta) {
        this.cuenta = cuenta;
    }
}
