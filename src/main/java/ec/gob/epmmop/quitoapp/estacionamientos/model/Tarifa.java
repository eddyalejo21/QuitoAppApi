package ec.gob.epmmop.quitoapp.estacionamientos.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "apptarifa")
public class Tarifa {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tar_secuencial")
	private Integer tarSecuencial;
	
	@Column(name = "tar_nombre")
	private String tarNombre;
	
	@Column(name = "tar_valor")
	private Double tarValor;
	
	@Column(name = "tar_estado")
	private Boolean tarEstado;

}
