package ec.gob.epmmop.quitoapp.peajes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PasadaDto {
    private Integer idPasada;
    private String placaVehiculo;
    private String sentido;
    private String tipoRegistro;
    private BigDecimal valorPasada;
    private LocalDateTime fechaPasada;
}
