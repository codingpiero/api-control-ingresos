package com.saturnotecnology.control.app.apis.ingresos.repository.model;

public class CrearIngresoModel {
    String tipoIngreso;
    String tipoDocumento;
    String numeroDocumento;
    String nombres;
    String apellidos;
    String placa;
    String motivo;
    String direccionDestino;
    String observaciones;

    public CrearIngresoModel() {
    }

    public CrearIngresoModel(String tipoDocumento, String tipoIngreso, String numeroDocumento, String nombres, String apellidos, String placa, String motivo, String direccionDestino, String observaciones) {
        this.tipoDocumento = tipoDocumento;
        this.tipoIngreso = tipoIngreso;
        this.numeroDocumento = numeroDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.placa = placa;
        this.motivo = motivo;
        this.direccionDestino = direccionDestino;
        this.observaciones = observaciones;
    }

    public String getTipoIngreso() {
        return tipoIngreso;
    }

    public void setTipoIngreso(String tipoIngreso) {
        this.tipoIngreso = tipoIngreso;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(String direccionDestino) {
        this.direccionDestino = direccionDestino;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "Ingreso{" +
                "tipoIngreso='" + tipoIngreso + '\'' +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", placa='" + placa + '\'' +
                ", motivo='" + motivo + '\'' +
                ", direccionDestino='" + direccionDestino + '\'' +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
