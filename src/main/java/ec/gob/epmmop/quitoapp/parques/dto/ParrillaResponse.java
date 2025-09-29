package ec.gob.epmmop.quitoapp.parques.dto;

import ec.gob.epmmop.quitoapp.parques.model.Parque;
import lombok.Data;

@Data
public class ParrillaResponse {

    private Integer idParrilla;
    private String nombreParrilla;
    private String detalleParrilla;
    private Integer capacidad;
    private String imagen;
    private String ubicacion;
    private String nombreGrupo;
    private Boolean perteneceGrupo;
    private String nombreParque;
    private Parque parque;
}
