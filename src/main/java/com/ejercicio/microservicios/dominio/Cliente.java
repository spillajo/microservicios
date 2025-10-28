package com.ejercicio.microservicios.dominio;

/**
 * Clase que representa a cliente en el negocio
 */

    public class Cliente extends Persona {
    private String clienteId;
    private String contrasenia;
    private boolean estado;

    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
