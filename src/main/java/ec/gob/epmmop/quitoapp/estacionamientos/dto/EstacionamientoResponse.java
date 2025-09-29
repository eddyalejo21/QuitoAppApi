package ec.gob.epmmop.quitoapp.estacionamientos.dto;

import lombok.Data;

@Data
public class EstacionamientoResponse {

    private Integer idEstacionamiento;
    private String nombreEstacionamiento;
    private String direccionEstacionamiento;
    private Integer capacidadEstacionamiento;
    private String imagenEstacionamiento;
    private String ubicacionEstacionamiento;
}
