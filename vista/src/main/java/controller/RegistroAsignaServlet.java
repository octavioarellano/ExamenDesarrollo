package controller;

import helper.AsignaDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

@WebServlet("/registroAsigna")
public class RegistroAsignaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idAsignacionStr = request.getParameter("idAsignacion");
        String idProfesorStr = request.getParameter("idProfesor");
        String diasClase = request.getParameter("diasClase");
        String horaInicioStr = request.getParameter("horaInicio");
        String horaFinStr = request.getParameter("horaFin");

        Integer idAsignacion = null;
        Integer idProfesor = null;
        LocalTime horaInicio = null;
        LocalTime horaFin = null;

        try {
            if (idAsignacionStr != null && !idAsignacionStr.isEmpty()) {
                idAsignacion = Integer.valueOf(idAsignacionStr);
            }
        } catch (NumberFormatException ignored) {}

        try {
            if (idProfesorStr != null && !idProfesorStr.isEmpty()) {
                idProfesor = Integer.valueOf(idProfesorStr);
            }
        } catch (NumberFormatException ignored) {}

        try {
            if (horaInicioStr != null && !horaInicioStr.isEmpty()) {
                horaInicio = LocalTime.parse(horaInicioStr);
            }
        } catch (DateTimeParseException ignored) {}

        try {
            if (horaFinStr != null && !horaFinStr.isEmpty()) {
                horaFin = LocalTime.parse(horaFinStr);
            }
        } catch (DateTimeParseException ignored) {}

        AsignaDTO dto = new AsignaDTO();
        dto.setIdAsignacion(idAsignacion);
        dto.setIdProfesor(idProfesor);
        dto.setDiasClase(diasClase);
        dto.setHoraInicio(horaInicio);
        dto.setHoraFin(horaFin);

        // TODO: llamar a servicio/DAO para guardar dto (reemplazar por implementación real)
        // Ejemplo: asignaService.save(dto);

        // Para demostración: enviar dto a una vista de resultado
        request.setAttribute("asigna", dto);
        request.getRequestDispatcher("/WEB-INF/resultadoRegistro.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Redirige o muestra formulario
        request.getRequestDispatcher("/registroAsigna.xhtml").forward(request, response);
    }
}