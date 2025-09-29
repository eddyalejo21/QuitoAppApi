package ec.gob.epmmop.quitoapp.peajes.dto;

import ec.gob.epmmop.quitoapp.peajes.model.Pasadas;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PasadasResponse {
    private String placaVehiculo;
    private Integer cantidadPasadas;
    private double totalPagar;
    private List<PasadaDto> pasadas;
}
