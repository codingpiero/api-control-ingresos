package com.saturnotecnology.control.app.apis.ingresos.repository.mappers;

import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

@Component
public class IngresoMapper implements RowMapper<IngresoModel>{
    @Override
    public IngresoModel mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new IngresoModel(
                rs.getLong("id"),
                rs.getString("tipo_ingreso"),
                rs.getString("tipo_documento"),
                rs.getString("numero_documento"),
                rs.getString("nombres"),
                rs.getString("apellidos"),
                rs.getString("placa"),
                rs.getString("motivo"),
                rs.getString("direccion_destino"),
                rs.getString("observaciones"),
                rs.getObject("fecha_ingreso", OffsetDateTime.class)
        );
    }
}
