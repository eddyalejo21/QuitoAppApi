package ec.gob.epmmop.quitoapp.security.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.security.CuentaNoActivadaException;
import ec.gob.epmmop.quitoapp.security.dto.LoginRequest;
import ec.gob.epmmop.quitoapp.security.dto.LoginResponse;
import ec.gob.epmmop.quitoapp.security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> login(@RequestBody LoginRequest request) {
        try {
            // 👉 ahora solo ejecuta el login, que envía el código al correo
            authService.login(request);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Inicio de sesión exitoso. Se ha enviado un código a tu correo.",
                            null // no retornamos token todavía
                    ));
        } catch (CuentaNoActivadaException e) {
            Map<String, Object> extra = new HashMap<>();
            extra.put("correo", e.getCorreo());
            extra.put("codigo", e.getToken()); // ⚠️ ojo: aquí este "token" en realidad es el código de 6 dígitos

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(401, e.getMessage(), extra));
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse<>(401, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }

    @GetMapping("/resend-token")
    public ResponseEntity<ApiResponse<String>> enviarCorreoActivacion(@RequestParam String correo) {
        try {
            authService.reenviarToken(correo);
            return ResponseEntity.ok(
                    new ApiResponse<>(200, "Proceso completado.", "OK")
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }
}
