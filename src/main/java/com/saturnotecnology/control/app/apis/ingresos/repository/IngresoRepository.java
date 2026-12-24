package com.saturnotecnology.control.app.apis.ingresos.repository;

import com.saturnotecnology.control.app.apis.ingresos.repository.mappers.IngresoMapper;
import com.saturnotecnology.control.app.apis.ingresos.repository.mappers.ListIngresoMapper;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.CrearIngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoFilter;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.IngresoModel;
import com.saturnotecnology.control.app.apis.ingresos.repository.model.ListIngresoModel;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class IngresoRepository {
    private final NamedParameterJdbcTemplate jdbc;
    private final IngresoMapper ingresoMapper;
    private final ListIngresoMapper listIngresoMapper;

    public IngresoRepository(
            NamedParameterJdbcTemplate jdbc,
            IngresoMapper ingresoMapper,
            ListIngresoMapper listIngresoMapper
    ) {
        this.jdbc = jdbc;
        this.ingresoMapper = ingresoMapper;
        this.listIngresoMapper = listIngresoMapper;
    }

    public List<ListIngresoModel> listar(IngresoFilter filtro, int offset, int limit) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        String where = buildWhere(filtro, params);
        params.addValue("offset", offset);
        params.addValue("limit", limit);

        String sql = """
                SELECT
                    id,
                    tipo_ingreso,
                    tipo_documento,
                    numero_documento,
                    nombres_visita,
                    apellidos_visita,
                    placa,
                    CONCAT_WS(', ', NULLIF(direccion_visita, ''), NULLIF(motivo_ingreso, '')) AS informacion_ingreso,
                    fecha_ingreso,
                    fecha_salida
                FROM control.ingresos
                """ + where + """
                ORDER BY fecha_ingreso DESC, id DESC
                OFFSET :offset LIMIT :limit
                """;
        return jdbc.query(sql, params, listIngresoMapper);
    }

    public long totalRegistros(IngresoFilter filtro) {
        MapSqlParameterSource params = new MapSqlParameterSource();
        String where = buildWhere(filtro, params);
        String sql = "SELECT COUNT(*) FROM control.ingresos " + where;
        Long total = jdbc.queryForObject(sql, params, Long.class);
        return total != null ? total : 0L;
    }

    public Optional<IngresoModel> get(Long id) {
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);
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
                    fecha_ingreso,
                    fecha_salida
                FROM control.ingresos
                WHERE id = :id
                  AND deleted_at IS NULL
                """;
        return jdbc.query(sql, params, ingresoMapper).stream().findFirst();
    }

    public Long guardar(CrearIngresoModel data, String createdBy) {
        MapSqlParameterSource params = buildDataParams(data)
                .addValue("createdBy", createdBy);

        String sql = """
                INSERT INTO control.ingresos (
                    tipo_ingreso,
                    tipo_documento,
                    numero_documento,
                    nombres_visita,
                    apellidos_visita,
                    placa,
                    motivo_ingreso,
                    direccion_visita,
                    observaciones,
                    created_by
                )
                VALUES (
                    :tipoIngreso,
                    :tipoDocumento,
                    :numeroDocumento,
                    :nombresVisita,
                    :apellidosVisita,
                    :placa,
                    :motivoIngreso,
                    :direccionVisita,
                    :observaciones,
                    :createdBy
                )
                RETURNING id
                """;
        return jdbc.queryForObject(sql, params, Long.class);
    }

    public int update(Long id, CrearIngresoModel data, String updatedBy) {
        MapSqlParameterSource params = buildDataParams(data)
                .addValue("id", id)
                .addValue("updatedBy", updatedBy);

        String sql = """
                UPDATE control.ingresos
                SET tipo_ingreso = :tipoIngreso,
                    tipo_documento = :tipoDocumento,
                    numero_documento = :numeroDocumento,
                    nombres_visita = :nombresVisita,
                    apellidos_visita = :apellidosVisita,
                    placa = :placa,
                    motivo_ingreso = :motivoIngreso,
                    direccion_visita = :direccionVisita,
                    observaciones = :observaciones,
                    updated_at = NOW(),
                    updated_by = :updatedBy
                WHERE id = :id
                  AND deleted_at IS NULL
                """;
        return jdbc.update(sql, params);
    }

    public int registrarSalida(Long id, String updatedBy) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id)
                .addValue("updatedBy", updatedBy);

        String sql = """
                UPDATE control.ingresos
                SET fecha_salida = NOW(),
                    updated_at = NOW(),
                    updated_by = :updatedBy
                WHERE id = :id
                  AND deleted_at IS NULL
                  AND fecha_salida IS NULL
                """;
        return jdbc.update(sql, params);
    }

    public int softDelete(Long id, String deletedBy) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id)
                .addValue("deletedBy", deletedBy);

        String sql = """
                UPDATE control.ingresos
                SET deleted_at = NOW(),
                    deleted_by = :deletedBy
                WHERE id = :id
                  AND deleted_at IS NULL
                """;
        return jdbc.update(sql, params);
    }

    public boolean existsActivo(Long id) {
        MapSqlParameterSource params = new MapSqlParameterSource("id", id);
        String sql = """
                SELECT EXISTS (
                    SELECT 1
                    FROM control.ingresos
                    WHERE id = :id
                      AND deleted_at IS NULL
                )
                """;
        Boolean exists = jdbc.queryForObject(sql, params, Boolean.class);
        return Boolean.TRUE.equals(exists);
    }

    private MapSqlParameterSource buildDataParams(CrearIngresoModel data) {
        return new MapSqlParameterSource()
                .addValue("tipoIngreso", data.tipoIngreso())
                .addValue("tipoDocumento", data.tipoDocumento())
                .addValue("numeroDocumento", data.numeroDocumento())
                .addValue("nombresVisita", data.nombresVisita())
                .addValue("apellidosVisita", data.apellidosVisita())
                .addValue("placa", data.placa())
                .addValue("motivoIngreso", data.motivoIngreso())
                .addValue("direccionVisita", data.direccionVisita())
                .addValue("observaciones", data.observaciones());
    }

    private String buildWhere(IngresoFilter filtro, MapSqlParameterSource params) {
        StringBuilder where = new StringBuilder(" WHERE deleted_at IS NULL ");

        if (filtro.tipoIngreso() != null) {
            where.append(" AND tipo_ingreso = :tipoIngreso ");
            params.addValue("tipoIngreso", filtro.tipoIngreso());
        }
        if (filtro.numeroDocumento() != null) {
            where.append(" AND numero_documento = :numeroDocumento ");
            params.addValue("numeroDocumento", filtro.numeroDocumento());
        }
        if (filtro.placa() != null) {
            where.append(" AND placa = :placa ");
            params.addValue("placa", filtro.placa());
        }
        if (filtro.q() != null) {
            String escaped = filtro.q()
                    .replace("\\", "\\\\")
                    .replace("%", "\\%")
                    .replace("_", "\\_");
            where.append("""
                     AND (
                        nombres_visita ILIKE :q ESCAPE '\\'
                        OR apellidos_visita ILIKE :q ESCAPE '\\'
                        OR numero_documento ILIKE :q ESCAPE '\\'
                        OR placa ILIKE :q ESCAPE '\\'
                        OR direccion_visita ILIKE :q ESCAPE '\\'
                        OR motivo_ingreso ILIKE :q ESCAPE '\\'
                     )
                    """);
            params.addValue("q", "%" + escaped + "%");
        }
        if (filtro.fechaDesde() != null) {
            where.append(" AND fecha_ingreso >= :fechaDesde ");
            params.addValue("fechaDesde", filtro.fechaDesde());
        }
        if (filtro.fechaHastaExclusiva() != null) {
            where.append(" AND fecha_ingreso < :fechaHastaExclusiva ");
            params.addValue("fechaHastaExclusiva", filtro.fechaHastaExclusiva());
        }
        return where.toString();
    }
}
