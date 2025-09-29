package ec.gob.epmmop.quitoapp.security.dto;

import lombok.Data;
import lombok.Getter;

public record LoginRequest (String correo, String password) {}
