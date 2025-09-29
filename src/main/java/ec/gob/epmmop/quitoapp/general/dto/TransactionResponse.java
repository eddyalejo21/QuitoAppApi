package ec.gob.epmmop.quitoapp.general.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransactionResponse {

    private Integer requestId;
    private String referencia;
    private String estado;
    private BigDecimal monto;
    private String detalle;
    private String autorización;
    private LocalDateTime fecha;
}
