package com.saturnotecnology.control.app.apis.ingresos.repository.model;

import java.time.OffsetDateTime;

public class IngresoModel {
    private Long id;
    private String tipoIngreso;
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombres_visita;
    private String apellidos_visita;
    private String placa;
    private String motivo_ingreso;
    private String direccionVisita;
    private String observaciones;
    private OffsetDateTime fechaIngreso;

    public IngresoModel() {
    }

    public IngresoModel(Long id,String tipoIngreso, String tipoDocumento, String numeroDocumento, String nombres_visita, String apellidos_visita, String placa, String motivo_ingreso, String direccionVisita, String observaciones, OffsetDateTime fechaIngreso) {
        this.id = id;
        this.tipoIngreso = tipoIngreso;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombres_visita = nombres_visita;
        this.apellidos_visita = apellidos_visita;
        this.placa = placa;
        this.motivo_ingreso = motivo_ingreso;
        this.direccionVisita = direccionVisita;
        this.observaciones = observaciones;
        this.fechaIngreso = fechaIngreso;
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

    public String getNombres_visita() {
        return nombres_visita;
    }

    public void setNombres_visita(String nombres_visita) {
        this.nombres_visita = nombres_visita;
    }

    public String getApellidos_visita() {
        return apellidos_visita;
    }

    public void setApellidos_visita(String apellidos_visita) {
        this.apellidos_visita = apellidos_visita;
    }

    public String getMotivo_ingreso() {
        return motivo_ingreso;
    }

    public void setMotivo_ingreso(String motivo_ingreso) {
        this.motivo_ingreso = motivo_ingreso;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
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

    @Override
    public String toString() {
        return "IngresoModel{" +
                "id=" + id +
                ", tipoIngreso='" + tipoIngreso + '\'' +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", nombres_visita='" + nombres_visita + '\'' +
                ", apellidos_visita='" + apellidos_visita + '\'' +
                ", placa='" + placa + '\'' +
                ", motivo_ingreso='" + motivo_ingreso + '\'' +
                ", direccionVisita='" + direccionVisita + '\'' +
                ", observaciones='" + observaciones + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                '}';
    }
}
