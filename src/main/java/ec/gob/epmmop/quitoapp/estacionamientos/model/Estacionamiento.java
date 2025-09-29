package ec.gob.epmmop.quitoapp.estacionamientos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appestacionamiento")
public class Estacionamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "est_secuencial")
    private Integer estSecuencial;

    @Column(name = "est_nombre")
    private String estNombre;

    @Column(name = "est_direccion")
    private String estDireccion;

    @Column(name = "est_Capacidad")
    private Integer estCapacidad;

    @Column(name = "est_kalipsocode")
    private Integer estCodigoKalipso;

    @Column(name = "est_imagen")
    private String estImagen;

    @Column(name = "est_ubicacion")
    private String estUbicacion;

    @Column(name = "est_metro")
    private Boolean estMetro;

    @Column(name = "est_estado")
    private Boolean estEstado;

    @JoinColumn(name = "gre_secuencial", referencedColumnName = "gre_secuencial")
    @ManyToOne(fetch = FetchType.EAGER)
    private GrupoEstacionamiento grupoEstacionamiento;
}
