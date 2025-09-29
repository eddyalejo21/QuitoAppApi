package ec.gob.epmmop.quitoapp.security.dto;

import lombok.Data;

@Data
public class RegistroPersonaRequest {

    // Persona
    private String identificacion;
    private String nombre;
    private String telefono;

    // Usuario
    private String nickname;
    private String correo;
    private String clave;
}
