package com.saturnotecnology.control.app.apis.ingresos.repository.model;

public class ListIngresoModel {
    private Long id;
    private String tipoIngreso;
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombresVisita;
    private String apellidosVisita;
    private String placa;
    private String informacionIngreso;

    public ListIngresoModel() {
    }

    public ListIngresoModel(Long id,String tipoIngreso,String tipoDocumento,
                            String numeroDocumento,
                            String nombresVisita,
                            String apellidosVisita,
                            String placa,
                            String informacionIngreso) {
        this.id = id;
        this.tipoIngreso = tipoIngreso;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombresVisita = nombresVisita;
        this.apellidosVisita = apellidosVisita;
        this.placa = placa;
        this.informacionIngreso = informacionIngreso;
    }

    public String getInformacionIngreso() {
        return informacionIngreso;
    }

    public void setInformacionIngreso(String informacionIngreso) {
        this.informacionIngreso = informacionIngreso;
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

    @Override
    public String toString() {
        return "ListIngresoModel{" +
                "id=" + id +
                ", tipoIngreso='" + tipoIngreso + '\'' +
                ", tipoDocumento='" + tipoDocumento + '\'' +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", nombresVisita='" + nombresVisita + '\'' +
                ", apellidosVisita='" + apellidosVisita + '\'' +
                ", placa='" + placa + '\'' +
                ", informacionIngreso='" + informacionIngreso + '\'' +
                '}';
    }
}
