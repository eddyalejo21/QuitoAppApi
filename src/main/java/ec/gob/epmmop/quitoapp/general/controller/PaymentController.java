package ec.gob.epmmop.quitoapp.general.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.gob.epmmop.quitoapp.general.dto.PaymentRequest;
import ec.gob.epmmop.quitoapp.general.dto.PlacetoPayRequest;
import ec.gob.epmmop.quitoapp.general.dto.records.ValidationPaymentResponse;
import ec.gob.epmmop.quitoapp.general.dto.records.VerifyDto;
import ec.gob.epmmop.quitoapp.general.service.PaymentService;
import ec.gob.epmmop.quitoapp.general.service.PlacetoPayClient;
import ec.gob.epmmop.quitoapp.general.service.TransaccionService;
import ec.gob.epmmop.quitoapp.parques.dto.ParrillaRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {


    private final PaymentService paymentService;
    private final TransaccionService transaccionService;
    private final PlacetoPayClient placetoPayClient;
    private final ObjectMapper mapper;

    @PostMapping("/createSession")
    public ResponseEntity<Map<String, Object>> createSession(@RequestBody PaymentRequest request) {
        PlacetoPayRequest placetoPayRequest = paymentService.buildPlacetoPayRequest(request);
        Map<String, Object> response = placetoPayClient.crearSesion(placetoPayRequest);
        System.out.println(response);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/verifyPayment/{requestId}")
    public ResponseEntity<Map<String, Object>> verifyPayment(@PathVariable Integer requestId, @RequestBody ParrillaRequest request) {
        System.out.println("Parrilla rcibida: " + request.getIdParque());
        Map<String, Object> authRequest = paymentService.buildPlacetoPayVerificationRequest(requestId);
        Map<String, Object> response = placetoPayClient.consultarSesion(authRequest, requestId);
        VerifyDto dto = mapper.convertValue(response, VerifyDto.class);

        BigDecimal total = null;
        String currency = null;
        String authorization = null;

        if (dto.payment() != null && !dto.payment().isEmpty() && dto.payment().get(0) != null) {
            var p0 = dto.payment().get(0);
            if (p0.amount() != null && p0.amount().to() != null) {
                total = p0.amount().to().total();
                currency = p0.amount().to().currency();
            }
            authorization = p0.authorization();
        }

        ValidationPaymentResponse validation = ValidationPaymentResponse.builder()
                .requestId(dto.requestId())
                .status(dto.status().status())
                .message(dto.status().message())
                .date(dto.status().date())
                .email(dto.request().buyer().email())
                .reference(dto.request().payment().reference())
                .description(dto.request().payment().description())
                .total(total)
                .currency(currency)
                .authorization(authorization)
                .build();

        //Logica para guardar la transaccion y la parrila modificar de estado.
        transaccionService.registrarTransaccion(validation, request);

        return ResponseEntity.ok(response);
    }
}
