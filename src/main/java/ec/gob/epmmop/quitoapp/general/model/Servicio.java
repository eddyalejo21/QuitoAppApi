package ec.gob.epmmop.quitoapp.general.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appservicio")
public class Servicio {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ser_secuencial")
	private Integer serSecuencial;

	@Column(name = "ser_nombre")
	private String serNombre;

	@Column(name = "ser_codigo")
	private String serCodigo;

	@Column(name = "ser_precio")
	private Double serPrecio;

	@Column(name = "ser_estado")
	private Boolean serEstado;
}
