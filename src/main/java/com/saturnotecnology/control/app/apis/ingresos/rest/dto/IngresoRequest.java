package com.saturnotecnology.control.app.apis.ingresos.rest.dto;

import jakarta.validation.constraints.NotNull;

public record IngresoRequest (
        @NotNull
        String tipoIngreso,
        String tipoDocumento,
        String numeroDocumento,
        String nombres,
        String apellidos,
        String placa,
        String motivo,
        String direccionDestino,
        String observaciones)
{ }
