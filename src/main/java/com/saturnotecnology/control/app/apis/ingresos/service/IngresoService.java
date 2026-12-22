package com.saturnotecnology.control.app.apis.ingresos.service;

import com.saturnotecnology.control.app.apis.ingresos.repository.IngresoRepository;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.CrearIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.ListIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.rest.dto.IngresoRequest;
import com.saturnotecnology.control.app.global.error.AppException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngresoService {
    private final IngresoRepository repo;
    public IngresoService(IngresoRepository repo){
        this.repo = repo;
    }

    public Pagination<ListIngresoModel> listarIngresos(Integer page, Integer limit){
        if(page == null || limit == null){
            throw new AppException(HttpStatus.BAD_REQUEST,"INVALID_REQUEST","No ha enviado el page o limit.");
        }
        Long totalRegistros = repo.totalRegistros();
        int totalPaginas = (int) Math.ceil( ((double) totalRegistros / limit));
        if (page > totalPaginas){
            throw new AppException(HttpStatus.BAD_REQUEST,"INVALID_REQUEST","Pagina invalida.");
        }
        int offset = ((page - 1) * limit);
        List<ListIngresoModel> list = repo.listar(offset,limit);
        return new Pagination<ListIngresoModel>(totalRegistros,totalPaginas,page,limit,list);
    }
    public IngresoModel getIngreso(String id ){
        int codigo = validarNumber(id);
        return repo.get(codigo).orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND,"NOT_FOUND","Recurso no encontrado."));
    }
    public void guardarIngreso(IngresoRequest request){

        String tipoIngreso = cleanStringUpper(request.tipoIngreso());
        String tipoDocumento = cleanStringUpper(request.tipoDocumento());
        String numeroDocumento = cleanStringUpper(request.numeroDocumento());
        String nombresVisita = cleanStringLower(request.nombresVisita());
        String apellidosVisita = cleanStringLower(request.apellidosVisita());
        String placa = cleanStringUpper(request.placa());
        String motivoIngreso = cleanStringLower(request.motivoIngreso());
        String direccionVisita = cleanStringLower(request.direccionVisita());
        String observaciones = cleanStringLower(request.observaciones());

        if(!"PEATONAL".equals(tipoIngreso) && !"VEHICULAR".equals(tipoIngreso)){
            throw new AppException(HttpStatus.BAD_REQUEST,"INVALID_DATA","Tipo de ingreso invalido.");
        }

        if(tipoIngreso.equals("PEATONAL") && (numeroDocumento == null || tipoDocumento == null) ){
            throw new AppException(HttpStatus.BAD_REQUEST,"INVALID_DATA","Ingrese el tipo y numero de documento.");

        }
        if(tipoIngreso.equals("VEHICULAR")  && placa == null ){
            throw new AppException(HttpStatus.BAD_REQUEST,"BAD_REQUEST","Ingrese el numero de placa.");

        }

        CrearIngresoModel nuevoIngreso = new CrearIngresoModel();

        nuevoIngreso.setTipoIngreso(tipoIngreso);
        nuevoIngreso.setTipoDocumento(tipoDocumento);
        nuevoIngreso.setNumeroDocumento(numeroDocumento);
        nuevoIngreso.setNombresVisita(nombresVisita);
        nuevoIngreso.setApellidosVisita(apellidosVisita);
        nuevoIngreso.setPlaca(placa);
        nuevoIngreso.setMotivoIngreso(motivoIngreso);
        nuevoIngreso.setDireccionVisita(direccionVisita);
        nuevoIngreso.setObservaciones(observaciones);
        repo.guardar(nuevoIngreso);
    }
    public void removeIngreso(String id){
        int codigo = validarNumber(id);
        int filas = repo.delete(codigo);
        if(filas == 0 ){
            throw new AppException(HttpStatus.OK,"NOT_FOUND","Registro no encontrado.");
        }
    }

    private String cleanStringUpper(String texto){
       return (texto == null || texto.isBlank()) ? null : texto.strip().toUpperCase();
    }
    private String cleanStringLower(String texto){
        return (texto == null || texto.isBlank()) ? null : texto.strip().toLowerCase();
    }
    private int validarNumber(String dato){
        try {
            return Integer.parseInt(dato);
        }catch (NumberFormatException e){
            throw new AppException(HttpStatus.BAD_REQUEST,"INVALID_DATA","Codigo Invalido.");
        }
    }
}
