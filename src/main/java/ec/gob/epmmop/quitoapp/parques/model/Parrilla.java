package ec.gob.epmmop.quitoapp.parques.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appparrilla")
public class Parrilla {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "asa_secuencial")
	private Integer asaSecuencial;

	@Column(name = "asa_nombre")
	private String asaNombre;

	@Column(name = "asa_detalle")
	private String asaDetalle;

	@Column(name = "asa_capacidad")
	private Integer asaCapacidad;

	@Column(name = "asa_imagen")
	private String asaImagen;

	@Column(name = "asa_ubicacion")
	private String asaUbicacion;

	@Column(name = "asa_estado")
	private Boolean asaEstado;

	@Column(name = "asa_grupo")
	private Boolean asaGrupo;

	@Column(name = "asa_nombre_grupo")
	private String asaNombreGrupo;
	
	@JoinColumn(name = "par_secuencial", referencedColumnName = "par_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Parque parque;
}
