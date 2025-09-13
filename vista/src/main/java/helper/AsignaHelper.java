// java
package helper;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class AsignaHelper {

    public static AsignaDTO fromRequest(HttpServletRequest req) {
        AsignaDTO dto = new AsignaDTO();

        String sIdAsign = req.getParameter("idAsignacion");
        String sIdProf = req.getParameter("idProfesor");
        String sDias = req.getParameter("diasClase");
        String sHoraInicio = req.getParameter("horaInicio");
        String sHoraFin = req.getParameter("horaFin");

        if (sIdAsign != null && !sIdAsign.isBlank()) {
            try {
                dto.setIdAsignacion(Integer.valueOf(sIdAsign.trim()));
            } catch (NumberFormatException ignored) {
                dto.setIdAsignacion(null);
            }
        }

        if (sIdProf != null && !sIdProf.isBlank()) {
            try {
                dto.setIdProfesor(Integer.valueOf(sIdProf.trim()));
            } catch (NumberFormatException ignored) {
                dto.setIdProfesor(null);
            }
        }

        dto.setDiasClase(sDias != null ? sDias.trim() : "");

        try {
            dto.setHoraInicio(sHoraInicio != null && !sHoraInicio.isBlank() ? LocalTime.parse(sHoraInicio.trim()) : null);
        } catch (DateTimeParseException ignored) {
            dto.setHoraInicio(null);
        }

        try {
            dto.setHoraFin(sHoraFin != null && !sHoraFin.isBlank() ? LocalTime.parse(sHoraFin.trim()) : null);
        } catch (DateTimeParseException ignored) {
            dto.setHoraFin(null);
        }

        return dto;
    }

    public static List<String> validate(AsignaDTO dto) {
        List<String> errors = new ArrayList<>();

        if (dto.getIdProfesor() == null) {
            errors.add("ID del profesor inválido o vacío.");
        }
        if (dto.getDiasClase() == null || dto.getDiasClase().isBlank()) {
            errors.add("Días de clase no puede estar vacío.");
        }
        if (dto.getHoraInicio() == null) {
            errors.add("Hora de inicio inválida o vacía.");
        }
        if (dto.getHoraFin() == null) {
            errors.add("Hora de fin inválida o vacía.");
        }
        if (dto.getHoraInicio() != null && dto.getHoraFin() != null) {
            if (!dto.getHoraInicio().isBefore(dto.getHoraFin())) {
                errors.add("La hora de inicio debe ser anterior a la hora de fin.");
            }
        }

        return errors;
    }

    public static void populateRequestAttributes(HttpServletRequest req, AsignaDTO dto) {
        req.setAttribute("idAsignacionValue", dto.getIdAsignacion() != null ? dto.getIdAsignacion().toString() : "");
        req.setAttribute("idProfesorValue", dto.getIdProfesor() != null ? dto.getIdProfesor().toString() : "");
        req.setAttribute("diasClaseValue", dto.getDiasClase() != null ? dto.getDiasClase() : "");
        req.setAttribute("horaInicioValue", dto.getHoraInicio() != null ? dto.getHoraInicio().toString() : "");
        req.setAttribute("horaFinValue", dto.getHoraFin() != null ? dto.getHoraFin().toString() : "");
    }
}
