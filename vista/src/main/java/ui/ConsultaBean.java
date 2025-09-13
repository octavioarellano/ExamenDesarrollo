package ui;

import dao.AsignaDAO;
import helper.AsignaDTO;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.util.List;

@Named("consultaBean")
@RequestScoped
public class ConsultaBean {

    private List<AsignaDTO> asignaciones;

    @PostConstruct
    public void init() {
        AsignaDAO dao = new AsignaDAO();
        asignaciones = dao.consultaGeneral();
    }

    public List<AsignaDTO> getAsignaciones() {
        return asignaciones;
    }

    public void setAsignaciones(List<AsignaDTO> asignaciones) {
        this.asignaciones = asignaciones;
    }
}
