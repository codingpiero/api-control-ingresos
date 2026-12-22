package com.saturnotecnology.control.app.apis.ingresos.repository.model;

public class CrearIngresoModel {
    String tipoIngreso;
    String tipoDocumento;
    String numeroDocumento;
    String nombresVisita;
    String apellidosVisita;
    String placa;
    String motivoIngreso;
    String direccionVisita;
    String observaciones;

    public CrearIngresoModel() {
    }

    public CrearIngresoModel(String observaciones, String direccionVisita, String motivoIngreso, String placa, String apellidosVisita, String nombresVisita, String numeroDocumento, String tipoDocumento, String tipoIngreso) {
        this.observaciones = observaciones;
        this.direccionVisita = direccionVisita;
        this.motivoIngreso = motivoIngreso;
        this.placa = placa;
        this.apellidosVisita = apellidosVisita;
        this.nombresVisita = nombresVisita;
        this.numeroDocumento = numeroDocumento;
        this.tipoDocumento = tipoDocumento;
        this.tipoIngreso = tipoIngreso;
    }

    public String getTipoIngreso() {
        return tipoIngreso;
    }

    public void setTipoIngreso(String tipoIngreso) {
        this.tipoIngreso = tipoIngreso;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getDireccionVisita() {
        return direccionVisita;
    }

    public void setDireccionVisita(String direccionVisita) {
        this.direccionVisita = direccionVisita;
    }

    public String getMotivoIngreso() {
        return motivoIngreso;
    }

    public void setMotivoIngreso(String motivoIngreso) {
        this.motivoIngreso = motivoIngreso;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getApellidosVisita() {
        return apellidosVisita;
    }

    public void setApellidosVisita(String apellidosVisita) {
        this.apellidosVisita = apellidosVisita;
    }

    public String getNombresVisita() {
        return nombresVisita;
    }

    public void setNombresVisita(String nombresVisita) {
        this.nombresVisita = nombresVisita;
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

    @Override
    public String toString() {
        return "CrearIngresoModel{" +
                "tipoIngreso='" + tipoIngreso + '\'' +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", nombresVisita='" + nombresVisita + '\'' +
                ", apellidosVisita='" + apellidosVisita + '\'' +
                ", placa='" + placa + '\'' +
                ", motivoIngreso='" + motivoIngreso + '\'' +
                ", direccionVisita='" + direccionVisita + '\'' +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}
