package com.saturnotecnology.control.app.apis.ingresos.service;

import com.saturnotecnology.control.app.apis.ingresos.repository.IngresoRepository;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.CrearIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoFilter;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.ListIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.rest.dto.IngresoRequest;
import com.saturnotecnology.control.app.global.error.AppException;
import com.saturnotecnology.control.app.global.response.PaginationResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;

@Service
public class IngresoService {
    private static final int MAX_LIMIT = 100;
    private static final Set<String> TIPOS_INGRESO_VALIDOS = Set.of("PEATONAL", "VEHICULAR");

    private final IngresoRepository repo;

    public IngresoService(IngresoRepository repo) {
        this.repo = repo;
    }

    public PaginationResponse<ListIngresoModel> listarIngresos(
            Integer page,
            Integer limit,
            String tipoIngreso,
            String numeroDocumento,
            String placa,
            String q,
            LocalDate fechaDesde,
            LocalDate fechaHasta
    ) {
        if (page == null || limit == null || page < 1 || limit < 1 || limit > MAX_LIMIT) {
            throw new AppException(
                    HttpStatus.BAD_REQUEST,
                    "INVALID_REQUEST",
                    "Parametros de paginacion invalidos (page >= 1, 1 <= limit <= " + MAX_LIMIT + ")."
            );
        }

        String tipoLimpio = cleanStringUpper(tipoIngreso);
        if (tipoLimpio != null && !TIPOS_INGRESO_VALIDOS.contains(tipoLimpio)) {
            throw new AppException(HttpStatus.BAD_REQUEST, "INVALID_DATA", "Tipo de ingreso invalido.");
        }

        if (fechaDesde != null && fechaHasta != null && fechaDesde.isAfter(fechaHasta)) {
            throw new AppException(
                    HttpStatus.BAD_REQUEST,
                    "INVALID_REQUEST",
                    "fechaDesde no puede ser mayor que fechaHasta."
            );
        }

        ZoneId zona = ZoneId.systemDefault();
        OffsetDateTime desde = fechaDesde != null ? fechaDesde.atStartOfDay(zona).toOffsetDateTime() : null;
        OffsetDateTime hastaExclusiva = fechaHasta != null ? fechaHasta.plusDays(1).atStartOfDay(zona).toOffsetDateTime() : null;

        IngresoFilter filtro = new IngresoFilter(
                tipoLimpio,
                cleanStringUpper(numeroDocumento),
                cleanStringUpper(placa),
                cleanStringLower(q),
                desde,
                hastaExclusiva
        );

        long totalRegistros = repo.totalRegistros(filtro);
        int totalPaginas = (int) Math.ceil((double) totalRegistros / limit);
        if (totalRegistros == 0 || page > totalPaginas) {
            return new PaginationResponse<>(totalRegistros, totalPaginas, page, limit, List.of());
        }

        int offset = (page - 1) * limit;
        List<ListIngresoModel> list = repo.listar(filtro, offset, limit);
        return new PaginationResponse<>(totalRegistros, totalPaginas, page, limit, list);
    }

    public IngresoModel getIngreso(Long id) {
        return repo.get(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "NOT_FOUND", "Recurso no encontrado."));
    }

    public Long guardarIngreso(IngresoRequest request) {
        CrearIngresoModel modelo = validarYConstruirModelo(request);
        return repo.guardar(modelo, obtenerUsuarioActual());
    }

    public void actualizarIngreso(Long id, IngresoRequest request) {
        CrearIngresoModel modelo = validarYConstruirModelo(request);
        int filas = repo.update(id, modelo, obtenerUsuarioActual());
        if (filas == 0) {
            throw new AppException(HttpStatus.NOT_FOUND, "NOT_FOUND", "Registro no encontrado.");
        }
    }

    public void registrarSalida(Long id) {
        int filas = repo.registrarSalida(id, obtenerUsuarioActual());
        if (filas == 0) {
            if (!repo.existsActivo(id)) {
                throw new AppException(HttpStatus.NOT_FOUND, "NOT_FOUND", "Registro no encontrado.");
            }
            throw new AppException(HttpStatus.CONFLICT, "SALIDA_YA_REGISTRADA", "La salida ya fue registrada anteriormente.");
        }
    }

    public void removeIngreso(Long id) {
        int filas = repo.softDelete(id, obtenerUsuarioActual());
        if (filas == 0) {
            throw new AppException(HttpStatus.NOT_FOUND, "NOT_FOUND", "Registro no encontrado.");
        }
    }

    private CrearIngresoModel validarYConstruirModelo(IngresoRequest request) {
        String tipoIngreso = cleanStringUpper(request.tipoIngreso());
        String tipoDocumento = cleanStringUpper(request.tipoDocumento());
        String numeroDocumento = cleanStringUpper(request.numeroDocumento());
        String nombresVisita = cleanStringLower(request.nombresVisita());
        String apellidosVisita = cleanStringLower(request.apellidosVisita());
        String placa = cleanStringUpper(request.placa());
        String motivoIngreso = cleanStringLower(request.motivoIngreso());
        String direccionVisita = cleanStringLower(request.direccionVisita());
        String observaciones = cleanStringLower(request.observaciones());

        if (tipoIngreso == null || !TIPOS_INGRESO_VALIDOS.contains(tipoIngreso)) {
            throw new AppException(HttpStatus.BAD_REQUEST, "INVALID_DATA", "Tipo de ingreso invalido.");
        }
        if ("PEATONAL".equals(tipoIngreso) && (numeroDocumento == null || tipoDocumento == null)) {
            throw new AppException(HttpStatus.BAD_REQUEST, "INVALID_DATA", "Ingrese el tipo y numero de documento.");
        }
        if ("VEHICULAR".equals(tipoIngreso) && placa == null) {
            throw new AppException(HttpStatus.BAD_REQUEST, "INVALID_DATA", "Ingrese el numero de placa.");
        }

        return new CrearIngresoModel(
                tipoIngreso,
                tipoDocumento,
                numeroDocumento,
                nombresVisita,
                apellidosVisita,
                placa,
                motivoIngreso,
                direccionVisita,
                observaciones
        );
    }

    private String obtenerUsuarioActual() {
        // TODO: obtener username desde SecurityContextHolder al agregar Spring Security + JWT
        return "system";
    }

    private String cleanStringUpper(String texto) {
        return (texto == null || texto.isBlank()) ? null : texto.strip().toUpperCase();
    }

    private String cleanStringLower(String texto) {
        return (texto == null || texto.isBlank()) ? null : texto.strip().toLowerCase();
    }
}
