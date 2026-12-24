package com.saturnotecnology.control.app.apis.ingresos.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record IngresoRequest(
        @NotBlank(message = "El tipo de ingreso es obligatorio.")
        @Size(max = 20, message = "El tipo de ingreso no debe exceder 20 caracteres.")
        String tipoIngreso,

        @Size(max = 20, message = "El tipo de documento no debe exceder 20 caracteres.")
        String tipoDocumento,

        @Size(max = 30, message = "El numero de documento no debe exceder 30 caracteres.")
        String numeroDocumento,

        @Size(max = 100, message = "Los nombres no deben exceder 100 caracteres.")
        String nombresVisita,

        @Size(max = 100, message = "Los apellidos no deben exceder 100 caracteres.")
        String apellidosVisita,

        @Size(max = 20, message = "La placa no debe exceder 20 caracteres.")
        String placa,

        @Size(max = 255, message = "El motivo de ingreso no debe exceder 255 caracteres.")
        String motivoIngreso,

        @Size(max = 255, message = "La direccion de visita no debe exceder 255 caracteres.")
        String direccionVisita,

        @Size(max = 500, message = "Las observaciones no deben exceder 500 caracteres.")
        String observaciones
) {}
