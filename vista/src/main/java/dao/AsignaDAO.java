package dao;

import helper.AsignaDTO;
import util.conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class AsignaDAO {

    public List<AsignaDTO> consultaGeneral() {
        List<AsignaDTO> lista = new ArrayList<>();
        String sql = "SELECT ID_asignacion, ID_profesor, ID_unidad, dia_semana, hora_inicio, hora_fin FROM Asigna";

        try (Connection conn = conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                AsignaDTO dto = new AsignaDTO();

                dto.setIdAsignacion(rs.getInt("ID_asignacion"));
                dto.setIdProfesor(rs.getInt("ID_profesor")); // si puede ser NULL usar rs.wasNull() después
                dto.setDiasClase(rs.getString("dia_semana"));

                Time tInicio = rs.getTime("hora_inicio");
                Time tFin = rs.getTime("hora_fin");
                if (tInicio != null) dto.setHoraInicio(tInicio.toLocalTime());
                if (tFin != null) dto.setHoraFin(tFin.toLocalTime());

                lista.add(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
