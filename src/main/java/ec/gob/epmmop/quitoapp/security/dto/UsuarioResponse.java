package ec.gob.epmmop.quitoapp.security.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioResponse {

    private String nickname;
    private String identificacionPersona;
    private String nombrePersona;
    private String telefonoPersona;
    private String correo;
}
