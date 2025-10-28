package com.ejercicio.microservicios.infraestructura.entidad;

import io.quarkus.hibernate.orm.panache.kotlin.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;

/**
 * Clase que representa a la tabla cuenta
 * */

@Entity
@Table(name = "cuenta")
public class CuentaEntidad extends PanacheEntity {
    @Column(name = "numero_cuenta")
    public String numeroCuenta;

    @Column(name = "tipo_cuenta")
    public String tipoCuenta;

    @Column(name = "saldo_inicial")
    public BigDecimal saldoInicial;

    public Boolean estado;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    public ClienteEntidad cliente;

    // getters y setters

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public ClienteEntidad getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntidad cliente) {
        this.cliente = cliente;
    }
}
