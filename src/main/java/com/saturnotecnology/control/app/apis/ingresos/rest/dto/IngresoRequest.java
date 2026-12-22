package com.saturnotecnology.control.app.apis.ingresos.rest.dto;

import jakarta.validation.constraints.NotNull;

public record IngresoRequest (
        @NotNull
        String tipoIngreso,
        String tipoDocumento,
        String numeroDocumento,
        String nombresVisita,
        String apellidosVisita,
        String placa,
        String motivoIngreso,
        String direccionVisita,
        String observaciones)
{ }
