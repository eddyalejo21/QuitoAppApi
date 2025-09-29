package ec.gob.epmmop.quitoapp.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegistroPersonaResponse {

    //Persona
    private Integer personaId;
//    private String identificacion;
    private String nombre;
//    private String correo;
//    private String telefono;

    //Usuario
//    private String nickname;
}
