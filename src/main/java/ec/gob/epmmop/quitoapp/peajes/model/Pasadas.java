package ec.gob.epmmop.quitoapp.peajes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "apppasada")
public class Pasadas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pas_secuencial")
    private Integer pasSecuencial;

    @Column(name = "pas_placa")
    private String pasPlaca;

    @Column(name = "pas_sentido")
    private String pasSentido;

    @Column(name = "pas_tipo")
    private String pasTipo;

    @Column(name = "pas_valor")
    private BigDecimal pasValor;

    @Column(name = "pas_fecha")
    private LocalDateTime pasFecha;
}
