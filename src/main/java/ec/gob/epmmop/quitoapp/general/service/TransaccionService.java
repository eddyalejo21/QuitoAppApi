package ec.gob.epmmop.quitoapp.general.service;

import ec.gob.epmmop.quitoapp.general.dto.TransactionResponse;
import ec.gob.epmmop.quitoapp.general.dto.records.ValidationPaymentResponse;
import ec.gob.epmmop.quitoapp.general.model.Transaccion;
import ec.gob.epmmop.quitoapp.general.repository.FormaDePagoRepository;
import ec.gob.epmmop.quitoapp.general.repository.ServicioRespository;
import ec.gob.epmmop.quitoapp.general.repository.TransaccionRepository;
import ec.gob.epmmop.quitoapp.parques.dto.ParrillaRequest;
import ec.gob.epmmop.quitoapp.parques.model.Parrilla;
import ec.gob.epmmop.quitoapp.parques.model.ReservaParrilla;
import ec.gob.epmmop.quitoapp.parques.repository.ParrillaRepository;
import ec.gob.epmmop.quitoapp.parques.repository.ReservaParrillaRepository;
import ec.gob.epmmop.quitoapp.security.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;
    private final UsuarioRepository usuarioRepository;
    private final FormaDePagoRepository formaDePagoRepository;
    private final ServicioRespository servicioRespository;
    private final ParrillaRepository parrillaRepository;
    private final ReservaParrillaRepository reservaParrillaRepository;

    public void registrarTransaccion(ValidationPaymentResponse request, ParrillaRequest parrillaRequest) {
        var usuario = usuarioRepository.findByUsuCorreo(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        var formaDePago = formaDePagoRepository.findByFrpSecuencial(1)
                .orElseThrow(() -> new IllegalArgumentException("Forma de pago no encontrada"));

        var servicio = servicioRespository.findBySerCodigo("PAR")
                .orElseThrow(() -> new IllegalArgumentException("Servicio no encontrado"));

        OffsetDateTime odt = OffsetDateTime.parse(request.getDate(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        LocalDateTime fechaConvert = odt.toLocalDateTime();

        if (request.getStatus().equalsIgnoreCase("APPROVED")) {
            System.out.println("Parrilla a buscar: " + parrillaRequest.getIdParque());
            var parrilla = parrillaRepository.findByAsaSecuencial(parrillaRequest.getIdParque())
                    .orElseThrow(() -> new IllegalArgumentException("Parrilla no encontrada"));

//            OffsetDateTime fechaReservaString = OffsetDateTime.parse(parrillaRequest.getFechaReserva(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
//            LocalDateTime fechaReservaConvert = odt.toLocalDateTime();

            LocalDate date = LocalDate.parse(parrillaRequest.getFechaReserva(), DateTimeFormatter.ISO_LOCAL_DATE);

            // 2025-09-28T00:00:00
            LocalDateTime ldt = date.atStartOfDay();

            ReservaParrilla reservaParrila = new ReservaParrilla();
            reservaParrila.setParrilla(parrilla);
            reservaParrila.setPersona(usuario.getPersona());
            reservaParrila.setRepFechaReserva(ldt);
            reservaParrila.setRepFechaRegistro(LocalDateTime.now());
            reservaParrila.setRepEstado(true);
            reservaParrillaRepository.save(reservaParrila);

        }

        Transaccion transaccion = new Transaccion();
        transaccion.setServicio(servicio);
        transaccion.setFormaDepago(formaDePago);
        transaccion.setPersona(usuario.getPersona());
        transaccion.setTrxRequestId(request.getRequestId());
        transaccion.setTrxReferencia(request.getReference());
        transaccion.setTrxEstado(request.getStatus());
        transaccion.setTrxMonto(request.getTotal());
        transaccion.setTrxDetalle(request.getDescription());
        transaccion.setTrxAutorizacion(request.getAuthorization());
        transaccion.setTrxFechaRegistro(fechaConvert);
        transaccionRepository.save(transaccion);

    }

    public List<TransactionResponse> obtenerTransaccion(String correo){
        var usuario = usuarioRepository.findByUsuCorreo(correo)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        System.out.println("Usuario: " + usuario.getUsuSecuencial() + " - " + usuario.getUsuCorreo());
        var listaTransacciones = transaccionRepository.listarTransacciones(usuario.getUsuSecuencial());

        if (listaTransacciones.isEmpty()) {
            throw new IllegalArgumentException("No existen transacciones");
        }

        return listaTransacciones.stream()
                .map(transaccion -> {
                    TransactionResponse response = new TransactionResponse();
                    response.setRequestId(transaccion.getTrxRequestId());
                    response.setReferencia(transaccion.getTrxReferencia());
                    response.setEstado(transaccion.getTrxEstado());
                    response.setMonto(transaccion.getTrxMonto());
                    response.setDetalle(transaccion.getTrxDetalle());
                    response.setFecha(transaccion.getTrxFechaRegistro());
                    return response;
                })
                .toList();

    }
}
