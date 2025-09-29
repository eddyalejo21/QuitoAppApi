package ec.gob.epmmop.quitoapp.security.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.security.dto.*;
import ec.gob.epmmop.quitoapp.security.repository.UsuarioRepository;
import ec.gob.epmmop.quitoapp.security.service.PersonaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class PersonaController {

    private final PersonaService personaService;
    private final UsuarioRepository usuarioRepository;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<RegistroPersonaResponse>> registrar(@RequestBody RegistroPersonaRequest request) {
        try {
            System.out.println("Request: " + request);
            RegistroPersonaResponse response = personaService.registrar(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(
                            HttpStatus.CREATED.value(),
                            "Usuario registrado correctamente", response));
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(400, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<ApiResponse<VerifyResponse>> verificar(@RequestBody VerifyRequest request) {
        try {
            VerifyResponse response = personaService.verificarToken(request);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(
                            HttpStatus.OK.value(),
                            response.confirmed() ? "Token válido" : "Token inválido",
                            response
                    ));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }

    @GetMapping("/exists")
    public ResponseEntity<ApiResponse<Boolean>> existeCorreo(@RequestParam String correo) {
        try {
            boolean existe = personaService.existeCorreo(correo);
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            HttpStatus.OK.value(),
                            existe ? "El correo ya existe" : "El correo no existe",
                            existe
                    )
            );
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }

    @GetMapping("/getUser/{correo}")
    public ResponseEntity<ApiResponse<UsuarioResponse>> obtenerUsuario(@PathVariable("correo") String correo) {
        try {
            UsuarioResponse usuario = personaService.obtenerUsuario(correo);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Usuario encontrado correctamente",
                            usuario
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

    @PostMapping("/actualizarNickname")
    public ResponseEntity<ApiResponse<UsuarioResponse>> actualizarNickname(@RequestBody UsuarioRequest request) {
        try {
            UsuarioResponse usuario = personaService.modificarUsuario(request);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Usuario modificado correctamente",
                            usuario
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
