// java
package helper;

import java.time.LocalTime;
import java.util.Objects;

public class AsignaDTO {
    private Integer idAsignacion;
    private Integer idProfesor;
    private String diasClase;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public AsignaDTO() {}

    public Integer getIdAsignacion() {
        return idAsignacion;
    }

    public void setIdAsignacion(Integer idAsignacion) {
        this.idAsignacion = idAsignacion;
    }

    public Integer getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(Integer idProfesor) {
        this.idProfesor = idProfesor;
    }

    public String getDiasClase() {
        return diasClase;
    }

    public void setDiasClase(String diasClase) {
        this.diasClase = diasClase;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    @Override
    public String toString() {
        return "AsignaDTO{" +
                "idAsignacion=" + idAsignacion +
                ", idProfesor=" + idProfesor +
                ", diasClase='" + diasClase + '\'' +
                ", horaInicio=" + horaInicio +
                ", horaFin=" + horaFin +
                '}';
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AsignaDTO)) return false;
        AsignaDTO that = (AsignaDTO) o;
        return Objects.equals(idAsignacion, that.idAsignacion) &&
                Objects.equals(idProfesor, that.idProfesor) &&
                Objects.equals(diasClase, that.diasClase) &&
                Objects.equals(horaInicio, that.horaInicio) &&
                Objects.equals(horaFin, that.horaFin);
    }

    public int hashCode() {
        return Objects.hash(idAsignacion, idProfesor, diasClase, horaInicio, horaFin);
    }
}
