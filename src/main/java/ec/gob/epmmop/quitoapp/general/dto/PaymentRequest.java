package ec.gob.epmmop.quitoapp.general.dto;

import lombok.Data;

@Data
public class PaymentRequest {

    private String correo;
    private String codigoServicio;
    private String nombreServicio;
    private double precio;
    private String ip;
}
