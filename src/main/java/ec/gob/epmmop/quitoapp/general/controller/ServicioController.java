package ec.gob.epmmop.quitoapp.general.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.general.dto.ServicioResponse;
import ec.gob.epmmop.quitoapp.general.service.ServicioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/service")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService servicioService;

    @GetMapping("/getService")
    public ResponseEntity<ApiResponse<ServicioResponse>> obtenerServicio(@RequestParam String codigo) {
        System.out.println("Codigo del servicio: " + codigo);
        try {
            ServicioResponse response = servicioService.obtenerServicio(codigo);
            return ResponseEntity.ok(
                new ApiResponse<>(200, "Servicio encontrado", response)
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
