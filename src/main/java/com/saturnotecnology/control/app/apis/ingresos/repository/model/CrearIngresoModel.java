package com.saturnotecnology.control.app.apis.ingresos.repository.model;

public record CrearIngresoModel(
        String tipoIngreso,
        String tipoDocumento,
        String numeroDocumento,
        String nombresVisita,
        String apellidosVisita,
        String placa,
        String motivoIngreso,
        String direccionVisita,
        String observaciones
) {}
