package com.saturnotecnology.control.app.apis.ingresos.rest;

import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.ListIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.rest.dto.IngresoRequest;
import com.saturnotecnology.control.app.apis.ingresos.service.IngresoService;
import com.saturnotecnology.control.app.global.response.ApiResponse;
import com.saturnotecnology.control.app.global.response.PaginationResponse;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/ingresos")
public class RestIngreso {
    private final IngresoService serv;

    public RestIngreso(IngresoService serv) {
        this.serv = serv;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginationResponse<ListIngresoModel>>> listar(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestParam(required = false) String tipoIngreso,
            @RequestParam(required = false) String numeroDocumento,
            @RequestParam(required = false) String placa,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta
    ) {
        PaginationResponse<ListIngresoModel> info = serv.listarIngresos(
                page, limit, tipoIngreso, numeroDocumento, placa, q, fechaDesde, fechaHasta
        );
        return ResponseEntity.ok(ApiResponse.ok(info, "Se encontraron resultados."));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IngresoModel>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(serv.getIngreso(id), "Recurso encontrado."));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Map<String, Long>>> guardar(@RequestBody @Valid IngresoRequest request) {
        Long id = serv.guardarIngreso(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(Map.of("id", id), "Ingreso creado."));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid IngresoRequest request
    ) {
        serv.actualizarIngreso(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Ingreso actualizado."));
    }

    @PatchMapping("/{id}/salida")
    public ResponseEntity<ApiResponse<Void>> registrarSalida(@PathVariable Long id) {
        serv.registrarSalida(id);
        return ResponseEntity.ok(ApiResponse.ok("Salida registrada."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> remove(@PathVariable Long id) {
        serv.removeIngreso(id);
        return ResponseEntity.ok(ApiResponse.ok("Ingreso eliminado."));
    }
}
