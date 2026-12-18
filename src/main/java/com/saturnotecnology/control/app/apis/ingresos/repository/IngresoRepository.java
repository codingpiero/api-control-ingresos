package com.saturnotecnology.control.app.apis.ingresos.repository;

import com.saturnotecnology.control.app.apis.ingresos.repository.mappers.IngresoMapper;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.CrearIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class IngresoRepository {
    private final JdbcTemplate jdbc;
    private final IngresoMapper ingresoMapper;
    public IngresoRepository(JdbcTemplate jdbc,IngresoMapper ingresoMapper){
        this.jdbc = jdbc;
        this.ingresoMapper = ingresoMapper;
    }

    public Optional<IngresoModel> get(int codigo){
        String sql = """
                SELECT 
                id,
                tipo_ingreso,
                tipo_documento,
                numero_documento,
                nombres,
                apellidos,
                placa,
                motivo,
                direccion_destino,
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
             nombres,
             apellidos,
             placa,
             motivo,
             direccion_destino,
             observaciones,
             created_by)
            VALUES
            (?, ?, ?, ?, ?, ?, ?, ?, ?,?)
            """;
        jdbc.update(
                sql,
                data.getTipoIngreso(),
                data.getTipoDocumento(),
                data.getNumeroDocumento(),
                data.getNombres(),
                data.getApellidos(),
                data.getPlaca(),
                data.getMotivo(),
                data.getDireccionDestino(),
                data.getObservaciones(),
                "system"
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
