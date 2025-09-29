package ec.gob.epmmop.quitoapp.parques.model;

import ec.gob.epmmop.quitoapp.security.model.Persona;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appreservaparrilla")
public class ReservaParrilla {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "rep_secuencial")
	private Integer repSecuencial;

	@Column(name = "rep_fechareg")
	private LocalDateTime repFechaRegistro;
	
	@Column(name = "rep_fechareserva")
	private LocalDateTime repFechaReserva;
	
	@Column(name = "rep_estado")
	private Boolean repEstado;
	
//	@JoinColumn(name = "par_secuencial", referencedColumnName = "par_secuencial")
//	@ManyToOne(fetch = FetchType.EAGER)
//	private Parque parque;
	
	@JoinColumn(name = "asa_secuencial", referencedColumnName = "asa_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Parrilla parrilla;
	
	@JoinColumn(name = "per_secuencial", referencedColumnName = "per_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Persona persona;
}
