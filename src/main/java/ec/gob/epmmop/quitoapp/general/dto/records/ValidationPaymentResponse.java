package ec.gob.epmmop.quitoapp.general.dto.records;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ValidationPaymentResponse {

    private Integer requestId;
    private String status;
    private String message;
    private String date;
    private String email;
    private String reference;
    private String description;
    private BigDecimal total;
    private String currency;
    private String authorization;
}
