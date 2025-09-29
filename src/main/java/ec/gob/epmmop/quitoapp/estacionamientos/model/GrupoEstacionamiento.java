package ec.gob.epmmop.quitoapp.estacionamientos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appgrupestaciona")
public class GrupoEstacionamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "gre_secuencial")
    private Integer greSecuencial;

    @Column(name = "gre_nombre")
    private String greNombre;

    @Column(name = "gre_estado")
    private Boolean greEstado;
}
