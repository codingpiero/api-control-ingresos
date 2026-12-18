package com.saturnotecnology.control.app.apis.ingresos.rest;

import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.rest.dto.IngresoRequest;
import com.saturnotecnology.control.app.apis.ingresos.service.IngresoService;
import com.saturnotecnology.control.app.global.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ingresos")
public class RestIngreso {
    private IngresoService serv;

    public RestIngreso(IngresoService serv){
        this.serv = serv;
    }

    @GetMapping
    public String listar(){
        return "listar ingresos";
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IngresoModel>> get(@PathVariable @Valid String id){
        return ResponseEntity.ok(ApiResponse.ok(serv.getIngreso(id),"Recurso encontrado."));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> guardar(@RequestBody @Valid IngresoRequest request){
        serv.guardarIngreso(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Ingreso creado."));
    }

    @PutMapping
    public String updated(){
        return "ingreso actualizado.";
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> remove(@PathVariable @Valid String id){
        serv.removeIngreso(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.ok("Ingreso eliminado"));
    }
}
