package com.saturnotecnology.control.app.apis.ingresos.repository.model;

import java.time.OffsetDateTime;

public record IngresoFilter(
        String tipoIngreso,
        String numeroDocumento,
        String placa,
        String q,
        OffsetDateTime fechaDesde,
        OffsetDateTime fechaHastaExclusiva
) {}
