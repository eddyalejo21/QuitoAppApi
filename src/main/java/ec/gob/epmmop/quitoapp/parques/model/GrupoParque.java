package ec.gob.epmmop.quitoapp.parques.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appgrupparque")
public class GrupoParque {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "grp_secuencial")
	private Integer grpSecuencial;
	
	@Column(name = "grp_nombre")
	private String grpNombre;

	@Column(name = "grp_estado")
	private Boolean grpEstado;

}
