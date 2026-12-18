package com.saturnotecnology.control.app.apis.ingresos.repository.model;

import java.time.OffsetDateTime;

public class IngresoModel {
    private Long id;
    private String tipoIngreso;
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombres;
    private String apellidos;
    private String placa;
    private String motivo;
    private String direccionDestino;
    private String observaciones;
    private OffsetDateTime fechaIngreso;

    public IngresoModel() {
    }

    public IngresoModel(Long id, String tipoIngreso, String numeroDocumento, String tipoDocumento, String nombres, String apellidos, String placa, String motivo, String direccionDestino, String observaciones,OffsetDateTime fechaIngreso) {
        this.id = id;
        this.tipoIngreso = tipoIngreso;
        this.numeroDocumento = numeroDocumento;
        this.tipoDocumento = tipoDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.placa = placa;
        this.motivo = motivo;
        this.direccionDestino = direccionDestino;
        this.observaciones = observaciones;
        this.fechaIngreso = fechaIngreso;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(String direccionDestino) {
        this.direccionDestino = direccionDestino;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getTipoIngreso() {
        return tipoIngreso;
    }

    public void setTipoIngreso(String tipoIngreso) {
        this.tipoIngreso = tipoIngreso;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OffsetDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(OffsetDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    @Override
    public String toString() {
        return "IngresoModel{" +
                "id=" + id +
                ", tipoIngreso='" + tipoIngreso + '\'' +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", placa='" + placa + '\'' +
                ", motivo='" + motivo + '\'' +
                ", direccionDestino='" + direccionDestino + '\'' +
                ", observaciones='" + observaciones + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                '}';
    }
}
