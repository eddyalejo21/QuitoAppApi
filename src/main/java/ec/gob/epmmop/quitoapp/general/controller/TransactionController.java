package ec.gob.epmmop.quitoapp.general.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.general.dto.ServicioResponse;
import ec.gob.epmmop.quitoapp.general.dto.TransactionResponse;
import ec.gob.epmmop.quitoapp.general.service.TransaccionService;
import ec.gob.epmmop.quitoapp.security.dto.UsuarioResponse;
import ec.gob.epmmop.quitoapp.security.service.PersonaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final PersonaService personaService;
    private final TransaccionService transaccionService;

    @GetMapping("/getTransactions/{correo}")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> obtenerTransaccionesPorUsuario(
            @PathVariable("correo") String correo) {
        System.out.println("Correo recibido: " + correo);
        try {
            var transacciones = transaccionService.obtenerTransaccion(correo);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Transacciones encontradas correctamente",
                            transacciones
                    )
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }
}
