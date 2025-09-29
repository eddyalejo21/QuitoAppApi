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
@Table(name = "APPUSUARIO")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USU_SECUENCIAL")
    private Integer usuSecuencial;

    @Column(name = "USU_CORREO")
    private String usuCorreo;

    @Column(name = "USU_NICKNAME", nullable = false)
    private String usuNickname;

    @Column(name = "USU_CLAVE", nullable = false)
    private String usuClave;

    @Column(name = "USU_RECUPERA")
    private Boolean usuRecupera;

    @Column(name = "USU_TOKEN")
    private Integer usuToken;

    @Column(name = "USU_TOKEN_CREA")
    private LocalDateTime usuTokenCrea;

    @Column(name = "USU_TOKEN_EXPIRA")
    private LocalDateTime usuTokenExpira;

    // Relación 1:1 con Persona
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PER_SECUENCIAL", nullable = false, unique = true)
    private Persona persona;
}
