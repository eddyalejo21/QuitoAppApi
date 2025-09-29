package ec.gob.epmmop.quitoapp.security;

public class CuentaNoActivadaException extends RuntimeException {

    private final String correo;
    private final Integer token;

    public CuentaNoActivadaException(String message, String correo, Integer token) {
        super(message);
        this.correo = correo;
        this.token = token;
    }

    public String getCorreo() {
        return correo;
    }

    public Integer getToken() {
        return token;
    }
}
