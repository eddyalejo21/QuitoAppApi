package ec.gob.epmmop.quitoapp.security.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "APPPERSONA")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PER_SECUENCIAL")
    private Integer perSecuencial;

    @Column(name = "PER_IDENTIFICACION")
    private String perIdentificacion;

    @Column(name = "PER_NOMBRE")
    private String perNombre;

    @Column(name = "PER_TELEFONO")
    private String perTelefono;

    @Column(name = "PER_FECHAREG")
    private LocalDateTime perFechaRegistro;

    @Column(name = "PER_ESTADO")
    private Boolean perEstado;

    // Relación 1:1 con Usuario
    @OneToOne(mappedBy = "persona", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Usuario usuario;
}
