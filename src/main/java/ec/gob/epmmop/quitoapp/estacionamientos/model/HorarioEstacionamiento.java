package ec.gob.epmmop.quitoapp.estacionamientos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "apphoresta")
public class HorarioEstacionamiento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "hes_secuencial")
	private Integer hesSecuencial;
	
	@Column(name = "hes_estado")
	private Boolean hesEstado;
	
	@JoinColumn(name = "est_secuencial", referencedColumnName = "est_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Estacionamiento estacionamiento;
	
	@JoinColumn(name = "hor_secuencial", referencedColumnName = "hor_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Horario horario;

}
