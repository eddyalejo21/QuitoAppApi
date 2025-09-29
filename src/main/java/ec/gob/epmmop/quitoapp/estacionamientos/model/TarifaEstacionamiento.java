package ec.gob.epmmop.quitoapp.estacionamientos.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "apptarifaesta")
public class TarifaEstacionamiento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tes_secuencial")
	private Integer tesSecuencial;
	
	@Column(name = "tes_estado")
	private Boolean tesEstado;
	
	@JoinColumn(name = "est_secuencial", referencedColumnName = "est_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Estacionamiento estacionamiento;
	
	@JoinColumn(name = "tar_secuencial", referencedColumnName = "tar_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Tarifa tarifa;
	
}
