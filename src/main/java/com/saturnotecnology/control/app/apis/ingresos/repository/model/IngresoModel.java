package com.saturnotecnology.control.app.apis.ingresos.repository.model;

import java.time.OffsetDateTime;

public class IngresoModel {
    private Long id;
    private String tipoIngreso;
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombresVisita;
    private String apellidosVisita;
    private String placa;
    private String motivoIngreso;
    private String direccionVisita;
    private String observaciones;
    private OffsetDateTime fechaIngreso;
    private OffsetDateTime fechaSalida;

    public IngresoModel() {
    }

    public IngresoModel(
            Long id,
            String tipoIngreso,
            String tipoDocumento,
            String numeroDocumento,
            String nombresVisita,
            String apellidosVisita,
            String placa,
            String motivoIngreso,
            String direccionVisita,
            String observaciones,
            OffsetDateTime fechaIngreso,
            OffsetDateTime fechaSalida
    ) {
        this.id = id;
        this.tipoIngreso = tipoIngreso;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombresVisita = nombresVisita;
        this.apellidosVisita = apellidosVisita;
        this.placa = placa;
        this.motivoIngreso = motivoIngreso;
        this.direccionVisita = direccionVisita;
        this.observaciones = observaciones;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getNombresVisita() {
        return nombresVisita;
    }

    public void setNombresVisita(String nombresVisita) {
        this.nombresVisita = nombresVisita;
    }

    public String getApellidosVisita() {
        return apellidosVisita;
    }

    public void setApellidosVisita(String apellidosVisita) {
        this.apellidosVisita = apellidosVisita;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMotivoIngreso() {
        return motivoIngreso;
    }

    public void setMotivoIngreso(String motivoIngreso) {
        this.motivoIngreso = motivoIngreso;
    }

    public String getDireccionVisita() {
        return direccionVisita;
    }

    public void setDireccionVisita(String direccionVisita) {
        this.direccionVisita = direccionVisita;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public OffsetDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(OffsetDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public OffsetDateTime getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(OffsetDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    @Override
    public String toString() {
        return "IngresoModel{" +
                "id=" + id +
                ", tipoIngreso='" + tipoIngreso + '\'' +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", nombresVisita='" + nombresVisita + '\'' +
                ", apellidosVisita='" + apellidosVisita + '\'' +
                ", placa='" + placa + '\'' +
                ", motivoIngreso='" + motivoIngreso + '\'' +
                ", direccionVisita='" + direccionVisita + '\'' +
                ", observaciones='" + observaciones + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                ", fechaSalida=" + fechaSalida +
                '}';
    }
}
