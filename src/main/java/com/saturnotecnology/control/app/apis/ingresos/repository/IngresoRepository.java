package com.saturnotecnology.control.app.apis.ingresos.repository;

import com.saturnotecnology.control.app.apis.ingresos.repository.mappers.IngresoMapper;
import com.saturnotecnology.control.app.apis.ingresos.repository.mappers.ListIngresoMapper;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.CrearIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.ListIngresoModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class IngresoRepository {
    private final JdbcTemplate jdbc;
    private final IngresoMapper ingresoMapper;
    private final ListIngresoMapper listIngresoMapper;
    public IngresoRepository(JdbcTemplate jdbc,IngresoMapper ingresoMapper,ListIngresoMapper listIngresoMapper){
        this.jdbc = jdbc;
        this.ingresoMapper = ingresoMapper;
        this.listIngresoMapper = listIngresoMapper;
    }
    public List<ListIngresoModel> listar(int offset, int limit){
        String sql = """ 
                SELECT
                id,
                tipo_ingreso,
                tipo_documento,
                numero_documento,
                nombres_visita,
                apellidos_visita,
                placa,
                CONCAT(direccion_visita,', ',motivo_ingreso) as informacion_ingreso
                from
                control.ingresos
                ORDER BY 
                fecha_ingreso DESC
                OFFSET ? LIMIT ? 
                """;
        return jdbc.query(sql,listIngresoMapper,offset,limit);
    }
    public Long totalRegistros(){
        String sql  = """
                SELECT 
                COUNT(*)
                FROM 
                control.ingresos
                """;
        return jdbc.queryForObject(sql,Long.class);
    }
    public Optional<IngresoModel> get(int codigo){
        String sql = """
                SELECT 
                id,
                tipo_ingreso,
                tipo_documento,
                numero_documento,
                nombres_visita,
                apellidos_visita,
                placa,
                motivo_ingreso,
                direccion_visita,
                observaciones,
                fecha_ingreso
                FROM 
                control.ingresos
                WHERE
                id = ? 
                ORDER BY 
                fecha_ingreso DESC;
                """;
        return jdbc.query(sql,ingresoMapper,codigo).stream().findFirst();
    }
    public void guardar(CrearIngresoModel data) {
        String sql = """
            INSERT INTO control.ingresos
            (tipo_ingreso,
             tipo_documento,
             numero_documento,
             nombres_visita,
             apellidos_visita,
             placa,
             motivo_ingreso,
             direccion_visita,
             observaciones)
            VALUES
            (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        jdbc.update(
                sql,
                data.getTipoIngreso(),
                data.getTipoDocumento(),
                data.getNumeroDocumento(),
                data.getNombresVisita(),
                data.getApellidosVisita(),
                data.getPlaca(),
                data.getMotivoIngreso(),
                data.getDireccionVisita(),
                data.getObservaciones()
        );
    }
    public int delete(int codigo){
        String sql = """
                DELETE FROM control.ingresos
                WHERE
                id = ? 
                """;
        return jdbc.update(sql,codigo);
    }
}
