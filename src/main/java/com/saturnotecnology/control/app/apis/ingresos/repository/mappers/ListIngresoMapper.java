package com.saturnotecnology.control.app.apis.ingresos.repository.mappers;

import com.saturnotecnology.control.app.apis.ingresos.repository.model.ListIngresoModel;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

@Component
public class ListIngresoMapper implements RowMapper<ListIngresoModel> {
    @Override
    public ListIngresoModel mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new ListIngresoModel(
                rs.getLong("id"),
                rs.getString("tipo_ingreso"),
                rs.getString("tipo_documento"),
                rs.getString("numero_documento"),
                rs.getString("nombres_visita"),
                rs.getString("apellidos_visita"),
                rs.getString("placa"),
                rs.getString("informacion_ingreso"),
                rs.getObject("fecha_ingreso", OffsetDateTime.class),
                rs.getObject("fecha_salida", OffsetDateTime.class)
        );
    }
}
