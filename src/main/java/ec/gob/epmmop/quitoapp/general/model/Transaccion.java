package ec.gob.epmmop.quitoapp.general.model;

import ec.gob.epmmop.quitoapp.security.model.Persona;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "apptransaccion")
public class Transaccion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "trx_secuencial")
	private Integer trxSecuencial;
	
	@Column(name = "trx_request_id")
	private Integer trxRequestId;
	
	@Column(name = "trx_transaccion_id")
	private String trxTransaccionId;
	
	@Column(name = "trx_referencia")
	private String trxReferencia;
	
	@Column(name = "trx_estado")
	private String trxEstado;
	
	@Column(name = "trx_url")
	private String trxUrl;
	
	@Column(name = "trx_monto")
	private BigDecimal trxMonto;
	
	@Column(name = "trx_detalle")
	private String trxDetalle;
	
	@Column(name = "trx_autorizacion")
	private String trxAutorizacion;
	
	@Column(name = "trx_transferencia")
	private String trxTransferencia;
	
	@Column(name = "trx_fechareg")
	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime trxFechaRegistro;
	
	@Column(name = "trx_fecharesp")
	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime trxFechaRespuesta;
	
	@JoinColumn(name = "frp_secuencial", referencedColumnName = "frp_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private FormaDePago formaDepago;

	@JoinColumn(name = "ser_secuencial", referencedColumnName = "ser_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Servicio servicio;

	@JoinColumn(name = "per_secuencial", referencedColumnName = "per_secuencial")
	@ManyToOne(fetch = FetchType.EAGER)
	private Persona persona;

}
