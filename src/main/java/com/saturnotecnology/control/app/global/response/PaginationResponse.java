package com.saturnotecnology.control.app.global.response;

import java.util.List;

public record PaginationResponse<T>(
        long totalRegistros,
        int totalPaginas,
        int pageActual,
        int limit,
        List<T> list
) {}
