package ec.gob.epmmop.quitoapp.estacionamientos.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "apphorarioesta")
public class Horario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "hor_secuencial")
	private Integer horSecuencial;
	
	@Column(name = "hor_horario")
	private String horHorario;
	
	@Column(name = "hor_estado")
	private Boolean horEstado;

}
